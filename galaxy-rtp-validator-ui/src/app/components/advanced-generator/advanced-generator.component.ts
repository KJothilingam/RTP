import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RtpService, TagInfo, TagBasedGenerateRequest, TagBasedResponse, TagRegistryResponse } from '../../services/rtp.service';

interface TagCombination {
  description: string;
  includedFields: string[];
  complexityScore: number;
  tags: string[];
}

interface GenerationSettings {
  numberOfMessages: number;
  maxCombinations: number;
  includeMandatory: boolean;
}

@Component({
  selector: 'app-advanced-generator',
  templateUrl: './advanced-generator.component.html',
  styleUrls: ['./advanced-generator.component.css'],
  standalone: true,
  imports: [CommonModule, FormsModule]
})
export class AdvancedGeneratorComponent implements OnInit {
  
  // Step-by-step wizard
  currentStep: number = 1;
  steps = [
    { title: 'Select Tags', description: 'Choose message components' },
    { title: 'Configure', description: 'Set generation parameters' },
    { title: 'Preview', description: 'Review and generate' },
    { title: 'Results', description: 'View and download' }
  ];
  
  // Tag management
  allTags: TagInfo[] = [];
  selectedTags: Set<string> = new Set();
  mandatoryTags: Set<string> = new Set();
  optionalTags: Set<string> = new Set();
  conditionalTags: Set<string> = new Set();
  categories: string[] = [];
  
  // Search and filtering
  searchQuery: string = '';
  selectedCategory: string = 'all';
  filteredTags: TagInfo[] = [];
  
  // Generation settings
  generationSettings: GenerationSettings = {
    numberOfMessages: 10,
    maxCombinations: 50,
    includeMandatory: true
  };
  
  // UI state
  loading: boolean = false;
  isLoading: boolean = false;
  
  // Results
  generationResult: TagBasedResponse | null = null;
  previewCombinationsList: TagCombination[] = [];
  
  // Message viewing
  selectedMessageIndex: number = 0;
  currentMessageIndex: number = 0;
  
  // Statistics
  tagStats = {
    total: 0,
    mandatory: 0,
    optional: 0,
    conditional: 0
  };
  
  constructor(private rtpService: RtpService) {}
  
  ngOnInit(): void {
    this.loadTagRegistry();
  }

  // Step navigation methods
  nextStep(): void {
    if (this.currentStep < 4) {
      this.currentStep++;
    }
  }

  previousStep(): void {
    if (this.currentStep > 1) {
      this.currentStep--;
    }
  }

  getStepTitle(): string {
    return this.steps[this.currentStep - 1]?.title || '';
  }

  getStepClass(stepNumber: number): string {
    if (stepNumber < this.currentStep) {
      return 'bg-green-500 text-white';
    } else if (stepNumber === this.currentStep) {
      return 'bg-blue-500 text-white';
    } else {
      return 'bg-slate-200 text-slate-600';
    }
  }
  
  /**
   * Load tag registry from the backend
   */
  loadTagRegistry(): void {
    this.loading = true;
    
    this.rtpService.getTagRegistry().subscribe({
      next: (response: TagRegistryResponse) => {
        if (response.success) {
          this.allTags = response.tags;
          this.categories = response.categories;
          
          // Categorize tags
          this.categorizeTags();
          
          // Set statistics
          this.tagStats = {
            total: response.statistics.totalTags,
            mandatory: response.statistics.mandatoryTags,
            optional: response.statistics.optionalTags,
            conditional: response.statistics.conditionalTags
          };
          
          // Auto-select mandatory tags
          this.autoSelectMandatoryTags();
          
          // Initialize filtered tags
          this.filteredTags = this.allTags;
          this.filterTags(); // Apply initial filtering
          
          console.log('Tag registry loaded:', this.allTags.length);
        } else {
          console.error('Error loading tag registry');
        }
        this.loading = false;
      },
      error: (error) => {
        console.error('Error loading tag registry:', error);
        this.loading = false;
      }
    });
  }
  
  /**
   * Categorize tags by type
   */
  categorizeTags(): void {
    this.mandatoryTags.clear();
    this.optionalTags.clear();
    this.conditionalTags.clear();
    
    this.allTags.forEach(tag => {
      switch (tag.type) {
        case 'MANDATORY':
          this.mandatoryTags.add(tag.name);
          break;
        case 'OPTIONAL':
          this.optionalTags.add(tag.name);
          break;
        case 'CONDITIONAL':
          this.conditionalTags.add(tag.name);
          break;
      }
    });
  }
  
  /**
   * Auto-select all mandatory tags
   */
  autoSelectMandatoryTags(): void {
    this.mandatoryTags.forEach(tagName => {
      this.selectedTags.add(tagName);
    });
  }
  
  /**
   * Toggle tag selection
   */
  toggleTagSelection(tag: TagInfo): void {
    if (tag.type === 'MANDATORY') {
      // Mandatory tags cannot be deselected
      return;
    }
    
    if (this.selectedTags.has(tag.name)) {
      this.selectedTags.delete(tag.name);
    } else {
      this.selectedTags.add(tag.name);
    }
  }
  
  /**
   * Check if tag is selected
   */
  isTagSelected(tag: TagInfo): boolean {
    return this.selectedTags.has(tag.name);
  }
  
  /**
   * Search functionality
   */
  onSearchChange(): void {
    this.filterTags();
  }
  
  /**
   * Filter tags based on search and category
   */
  filterTags(): void {
    let filtered = this.allTags;
    
    // Filter by search query
    if (this.searchQuery.trim()) {
      const query = this.searchQuery.toLowerCase();
      filtered = filtered.filter(tag => 
        tag.name.toLowerCase().includes(query) ||
        tag.description.toLowerCase().includes(query) ||
        tag.category.toLowerCase().includes(query)
      );
    }
    
    // Filter by category
    if (this.selectedCategory !== 'all') {
      const beforeCount = filtered.length;
      filtered = filtered.filter(tag => tag.category === this.selectedCategory);
      console.log(`Filtering by category '${this.selectedCategory}': ${beforeCount} -> ${filtered.length} tags`);
    }
    
    this.filteredTags = filtered;
  }

  /**
   * Handle category selection change
   */
  onCategoryChange(category: string): void {
    this.selectedCategory = category;
    this.filterTags();
    console.log(`Category changed to: ${category}, filtered tags count: ${this.filteredTags.length}`);
  }
  
  /**
   * Get filtered tags for display
   */
  getFilteredTags(): TagInfo[] {
    return this.filteredTags;
  }
  
  /**
   * Get category names
   */
  getCategoryNames(): string[] {
    return ['all', ...this.categories];
  }

  getCategoryCount(category: string): number {
    if (category === 'all') {
      return this.allTags.length;
    }
    return this.allTags.filter(tag => tag.category === category).length;
  }
  
  /**
   * Select all tags
   */
  selectAllTags(): void {
    this.allTags.forEach(tag => {
      this.selectedTags.add(tag.name);
    });
  }
  
  /**
   * Clear all selections (except mandatory)
   */
  clearSelection(): void {
    this.selectedTags.clear();
    this.autoSelectMandatoryTags();
  }
  
  /**
   * Preview tag combinations
   */
  previewCombinations(): void {
    const request = {
      selectedTags: Array.from(this.selectedTags)
    };
    
    this.rtpService.previewTagCombinations(request).subscribe({
      next: (response) => {
        if (response.success) {
          // Ensure each combination has a tags property
          this.previewCombinationsList = (response.combinations || []).map(combo => ({
            ...combo,
            tags: combo.tags || combo.includedFields || []
          }));
          console.log('Preview combinations loaded:', this.previewCombinationsList.length);
        } else {
          console.error('Error loading preview combinations');
        }
      },
      error: (error) => {
        console.error('Error loading preview combinations:', error);
      }
    });
  }
  
  /**
   * Generate messages
   */
  generateMessages(): void {
    this.isLoading = true;
    
    const request: TagBasedGenerateRequest = {
      numberOfFiles: this.generationSettings.numberOfMessages,
      messageType: 'PACS.008',
      selectedTags: Array.from(this.selectedTags),
      generationSettings: this.generationSettings
    };
    
    this.rtpService.generateTagBasedMessages(request).subscribe({
      next: (response: TagBasedResponse) => {
        this.generationResult = response;
        this.isLoading = false;
        
        if (response.success) {
          console.log('Messages generated successfully:', response.totalMessages);
        } else {
          console.error('Error generating messages:', response.errorMessage);
        }
      },
      error: (error) => {
        console.error('Error generating messages:', error);
        this.isLoading = false;
      }
    });
  }
  
  /**
   * Download generated files
   */
  downloadFiles(): void {
    if (!this.generationResult?.filePaths) {
      return;
    }
    
    this.rtpService.downloadGeneratedFiles(this.generationResult.filePaths).subscribe({
      next: (blob) => {
        const url = window.URL.createObjectURL(blob);
        const link = document.createElement('a');
        link.href = url;
        link.download = 'generated-messages.zip';
        document.body.appendChild(link);
        link.click();
        document.body.removeChild(link);
        window.URL.revokeObjectURL(url);
      },
      error: (error) => {
        console.error('Error downloading files:', error);
      }
    });
  }

  /**
   * Get mandatory tag count
   */
  getMandatoryCount(): number {
    return this.mandatoryTags.size;
  }

  /**
   * Get optional tag count
   */
  getOptionalCount(): number {
    return this.optionalTags.size;
  }

  /**
   * Get conditional tag count
   */
  getConditionalCount(): number {
    return this.conditionalTags.size;
  }

  /**
   * Get formatted date
   */
  getFormattedDate(): string {
    return new Date().toLocaleString();
  }

  /**
   * Get included fields for combination
   */
  getIncludedFields(combination: TagCombination): string[] {
    return combination.includedFields || [];
  }

  /**
   * Get tag type CSS class
   */
  getTagTypeClass(tagType: string): string {
    switch (tagType) {
      case 'MANDATORY':
        return 'bg-red-100 text-red-800';
      case 'OPTIONAL':
        return 'bg-blue-100 text-blue-800';
      case 'CONDITIONAL':
        return 'bg-yellow-100 text-yellow-800';
      default:
        return 'bg-gray-100 text-gray-800';
    }
  }

  /**
   * Get included fields count for combination
   */
  getIncludedFieldsCount(combination: TagCombination): number {
    return combination.includedFields ? combination.includedFields.length : 0;
  }

  /**
   * Message navigation methods
   */
  previousMessage(): void {
    if (this.currentMessageIndex > 0) {
      this.currentMessageIndex--;
      this.selectedMessageIndex = this.currentMessageIndex;
    }
  }

  nextMessage(): void {
    if (this.generationResult?.generatedMessages && 
        this.currentMessageIndex < this.generationResult.generatedMessages.length - 1) {
      this.currentMessageIndex++;
      this.selectedMessageIndex = this.currentMessageIndex;
    }
  }

  /**
   * Get current message
   */
  getCurrentMessage(): any {
    if (this.generationResult?.generatedMessages && 
        this.generationResult.generatedMessages.length > 0) {
      return this.generationResult.generatedMessages[this.currentMessageIndex];
    }
    return null;
  }

  /**
   * Get current message XML content
   */
  getCurrentMessageXml(): string {
    const currentMessage = this.getCurrentMessage();
    return currentMessage?.xml || '';
  }

  /**
   * Copy current message to clipboard
   */
  copyMessageToClipboard(): void {
    const xmlContent = this.getCurrentMessageXml();
    if (xmlContent) {
      navigator.clipboard.writeText(xmlContent).then(() => {
        console.log('Message copied to clipboard');
      }).catch(err => {
        console.error('Failed to copy message: ', err);
      });
    }
  }

  /**
   * Copy to clipboard (alias for copyMessageToClipboard)
   */
  copyToClipboard(): void {
    this.copyMessageToClipboard();
  }

  /**
   * Download current message
   */
  downloadCurrentMessage(): void {
    const currentMessage = this.getCurrentMessage();
    if (currentMessage?.xml) {
      const blob = new Blob([currentMessage.xml], { type: 'application/xml' });
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = `pacs.008.${this.currentMessageIndex + 1}.xml`;
      document.body.appendChild(link);
      link.click();
      document.body.removeChild(link);
      window.URL.revokeObjectURL(url);
    }
  }

  /**
   * Download all messages
   */
  downloadAllMessages(): void {
    if (this.generationResult?.generatedMessages) {
      this.generationResult.generatedMessages.forEach((message, index) => {
        if (message.xml) {
          const blob = new Blob([message.xml], { type: 'application/xml' });
          const url = window.URL.createObjectURL(blob);
          const link = document.createElement('a');
          link.href = url;
          link.download = `pacs.008.${index + 1}.xml`;
          document.body.appendChild(link);
          link.click();
          document.body.removeChild(link);
          window.URL.revokeObjectURL(url);
        }
      });
    }
  }

  /**
   * Load preset configuration
   */
  loadPreset(): void {
    // TODO: Implement preset loading functionality
    console.log('Load preset functionality not implemented yet');
  }

  /**
   * Clear form
   */
  clearForm(): void {
    this.selectedTags.clear();
    this.autoSelectMandatoryTags();
    this.generationResult = null;
    this.previewCombinationsList = [];
    this.selectedMessageIndex = 0;
    this.currentMessageIndex = 0;
    this.searchQuery = '';
    this.selectedCategory = 'all';
    this.filteredTags = this.allTags;
    this.filterTags(); // Apply filtering after reset
  }

}
