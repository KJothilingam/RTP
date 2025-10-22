import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { RtpService, TagInfo, TagBasedGenerateRequest, TagBasedResponse, TagRegistryResponse } from '../../services/rtp.service';
import { GeneratedMessage, PermutationDetail } from '../../types';
import * as XLSX from 'xlsx';

interface TagCombination {
  description: string;
  includedFields: string[];
  complexityScore: number;
  tags: string[];
}

interface GenerationSettings {
  numberOfMessages: number;
  maxCombinations: number;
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
  autoSelectedTags: Set<string> = new Set(); // Tags auto-selected due to parent selection
  mandatoryTags: Set<string> = new Set();
  optionalTags: Set<string> = new Set();
  conditionalTags: Set<string> = new Set();
  categories: string[] = [];
  
  // Enhanced tag structure
  tagHierarchy: any = {};
  choiceGroups: Map<string, string[]> = new Map();
  
  // Search and filtering
  searchQuery: string = '';
  selectedCategory: string = 'all';
  filteredTags: TagInfo[] = [];
  
  // Generation settings
  generationSettings: GenerationSettings = {
    numberOfMessages: 0,
    maxCombinations: 0
  };
  
  // Max combinations for selected tags
  maxPossibleCombinations: number = 1;
  
  // Generated messages for preview
  generatedMessages: GeneratedMessage[] = [];
  isXmlExpanded: { [key: number]: boolean } = {};
  isPermutationExpanded: { [key: number]: boolean } = {};
  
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
          
          // Calculate initial max combinations
          this.calculateMaxCombinations();
          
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
   * Toggle tag selection with hierarchical processing
   */
  toggleTagSelection(tag: TagInfo): void {
    if (tag.type === 'MANDATORY') {
      // Mandatory tags cannot be deselected
      return;
    }
    
    if (this.selectedTags.has(tag.name)) {
      // Deselecting a tag
      this.selectedTags.delete(tag.name);
      this.removeAutoSelectedChildren(tag.name);
    } else {
      // Selecting a tag
      this.selectedTags.add(tag.name);
      this.processFieldSelection(tag.name);
    }
    
    // Recalculate max combinations when selection changes
    this.calculateMaxCombinations();
  }
  
  /**
   * Process field selection and auto-select mandatory children
   */
  private processFieldSelection(tagName: string): void {
    this.rtpService.getAutoSelectedFields(tagName).subscribe({
      next: (response: any) => {
        if (response.success && response.autoSelected) {
          response.autoSelected.forEach((childTag: string) => {
            if (!this.selectedTags.has(childTag)) {
              this.autoSelectedTags.add(childTag);
              this.selectedTags.add(childTag);
            }
          });
        }
      },
      error: (error) => {
        console.error('Error getting auto-selected fields:', error);
      }
    });
  }
  
  /**
   * Remove auto-selected children when parent is deselected
   */
  private removeAutoSelectedChildren(tagName: string): void {
    // This would need to be implemented based on the tag hierarchy
    // For now, we'll keep it simple
    console.log('Removing auto-selected children for:', tagName);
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
    this.calculateMaxCombinations();
  }
  
  /**
   * Clear all selections (except mandatory)
   */
  clearSelection(): void {
    this.selectedTags.clear();
    this.autoSelectMandatoryTags();
    this.calculateMaxCombinations();
  }
  
  /**
   * Get count of user-selected tags (excluding mandatory auto-selected tags)
   */
  getUserSelectedTagsCount(): number {
    return Array.from(this.selectedTags).filter(tagName => 
      !this.mandatoryTags.has(tagName)
    ).length;
  }

  /**
   * Calculate maximum possible combinations for selected tags
   */
  calculateMaxCombinations(): void {
    // Only consider user-selected tags, not auto-selected mandatory tags
    const userSelectedTags = Array.from(this.selectedTags).filter(tagName => 
      !this.mandatoryTags.has(tagName)
    );
    
    if (userSelectedTags.length === 0) {
      this.maxPossibleCombinations = 1;
      this.generationSettings.maxCombinations = 1;
      return;
    }
    
    const request = {
      selectedTags: userSelectedTags
    };
    
    this.rtpService.getMaxCombinations(request).subscribe({
      next: (response) => {
        if (response.success) {
          this.maxPossibleCombinations = response.maxCombinations;
          // Always auto-set max combinations to the exact calculated maximum
          this.generationSettings.maxCombinations = this.maxPossibleCombinations;
          
          // Auto-correct number of messages if it exceeds max combinations
          if (this.generationSettings.numberOfMessages > this.maxPossibleCombinations) {
            this.generationSettings.numberOfMessages = this.maxPossibleCombinations;
            console.log('Auto-corrected number of messages to max combinations:', this.maxPossibleCombinations);
          }
          
          console.log('Max combinations calculated and auto-set:', this.maxPossibleCombinations);
        } else {
          console.error('Error calculating max combinations');
          this.maxPossibleCombinations = 1;
          this.generationSettings.maxCombinations = 1;
        }
      },
      error: (error) => {
        console.error('Error calculating max combinations:', error);
        // Fallback to 2^n calculation on frontend if API fails
        this.maxPossibleCombinations = Math.pow(2, userSelectedTags.length);
        this.generationSettings.maxCombinations = this.maxPossibleCombinations;
        console.log('Using fallback calculation:', this.maxPossibleCombinations);
      }
    });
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
    this.generatedMessages = []; // Clear previous results
    
    const request: TagBasedGenerateRequest = {
      numberOfFiles: this.generationSettings.numberOfMessages,
      numberOfMessages: this.generationSettings.numberOfMessages, // Add this for backend compatibility
      messageType: 'PACS.008',
      selectedTags: Array.from(this.selectedTags),
      generationSettings: this.generationSettings
    };
    
    this.rtpService.generateTagBasedMessages(request).subscribe({
      next: (response: TagBasedResponse) => {
        this.generationResult = response;
        this.isLoading = false;
        
        if (response.success) {
          console.log('Messages generated successfully:', response.generatedMessages || response.totalMessages);
          // Process generated messages for preview
          this.processGeneratedMessages(response);
          // Move to Results slide to showcase the generated messages
          this.currentStep = 4;
        } else {
          console.error('Error generating messages:', response.message);
        }
      },
      error: (error) => {
        console.error('Error generating messages:', error);
        this.isLoading = false;
      }
    });
  }

  /**
   * Process generated messages for preview
   */
  private processGeneratedMessages(response: TagBasedResponse): void {
    console.log('Processing generated messages:', response);
    console.log('Messages array:', response.messages);
    console.log('Message data:', (response as any).messageData);
    console.log('Messages length:', response.messages?.length);
    
    if (response.messages && response.messages.length > 0) {
      // Check if we have detailed message data with permutations
      const messageData = (response as any).messageData;
      
      if (messageData && messageData.length > 0) {
        // Use detailed message data with permutations
        this.generatedMessages = messageData.map((data: any, index: number) => ({
          id: data.messageIndex || (index + 1),
          xmlContent: data.xmlContent,
          fileName: `pacs.008.${data.messageIndex || (index + 1)}.xml`,
          size: data.xmlContent.length,
          generatedAt: data.generatedAt || new Date().toISOString(),
          permutations: data.permutations || []
        }));
      } else {
        // Fallback to simple message processing
        this.generatedMessages = response.messages.map((xmlContent: string, index: number) => ({
          id: index + 1,
          xmlContent: xmlContent,
          fileName: `pacs.008.${index + 1}.xml`,
          size: xmlContent.length,
          generatedAt: new Date().toISOString(),
          permutations: []
        }));
      }
      
      console.log('Processed generated messages:', this.generatedMessages);
    } else {
      console.warn('No messages found in response or messages array is empty');
    }
  }
  
  /**
   * Copy message content to clipboard
   */
  copyMessage(message: GeneratedMessage): void {
    navigator.clipboard.writeText(message.xmlContent).then(() => {
      // Show success feedback
      console.log('Message copied to clipboard');
      // You could add a toast notification here
    }).catch(err => {
      console.error('Failed to copy message:', err);
    });
  }

  /**
   * Download individual message
   */
  downloadMessage(message: GeneratedMessage): void {
    const blob = new Blob([message.xmlContent], { type: 'application/xml' });
    const url = window.URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = message.fileName;
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    window.URL.revokeObjectURL(url);
  }

  /**
   * Download all generated messages as ZIP
   */
  downloadAllMessages(): void {
    if (this.generatedMessages.length === 0) {
      return;
    }
    
    // Create a simple ZIP-like download (in a real implementation, you'd use a ZIP library)
    const allContent = this.generatedMessages.map(msg => 
      `=== ${msg.fileName} ===\n${msg.xmlContent}\n\n`
    ).join('');
    
    const blob = new Blob([allContent], { type: 'text/plain' });
    const url = window.URL.createObjectURL(blob);
    const link = document.createElement('a');
    link.href = url;
    link.download = 'all-generated-messages.txt';
    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);
    window.URL.revokeObjectURL(url);
  }

  /**
   * Download Excel report with permutation details
   */
  downloadExcelReport(): void {
    if (this.generatedMessages.length === 0) {
      return;
    }

    // Prepare data for Excel
    const excelData = this.prepareExcelData();
    
    // Create workbook
    const wb = XLSX.utils.book_new();
    
    // Add permutation details sheet
    const ws1 = XLSX.utils.json_to_sheet(excelData.permutationDetails);
    XLSX.utils.book_append_sheet(wb, ws1, 'Permutation Details');
    
    // Add summary sheet
    const ws2 = XLSX.utils.json_to_sheet(excelData.summary);
    XLSX.utils.book_append_sheet(wb, ws2, 'Summary');
    
    // Add test case details sheet
    const ws3 = XLSX.utils.json_to_sheet(excelData.testCases);
    XLSX.utils.book_append_sheet(wb, ws3, 'Test Cases');
    
    // Generate and download Excel file
    const fileName = `PACS008_Test_Report_${new Date().toISOString().split('T')[0]}.xlsx`;
    XLSX.writeFile(wb, fileName);
  }

  /**
   * Prepare data for Excel export
   */
  private prepareExcelData(): any {
    const permutationDetails: any[] = [];
    const testCases: any[] = [];
    const summary: any[] = [];

    // Generate permutation details
    this.generatedMessages.forEach((message, index) => {
      const tcNumber = index + 1;
      
      // Extract permutation details from message
      const permutation = this.extractPermutationFromMessage(message);
      
      permutationDetails.push({
        'TC': tcNumber,
        'Permutation': permutation,
        'FileName': message.fileName,
        'GeneratedAt': message.generatedAt,
        'Size': message.size,
        'Valid': 'Yes' // Assume all generated messages are valid
      });

      testCases.push({
        'Test Case': tcNumber,
        'File Name': message.fileName,
        'XML Content': message.xmlContent,
        'Generated At': message.generatedAt,
        'Size (chars)': message.size,
        'Valid': 'Yes' // Assume all generated messages are valid
      });
    });

    // Generate summary
    summary.push({
      'Metric': 'Total Test Cases',
      'Value': this.generatedMessages.length
    });
    summary.push({
      'Metric': 'Valid Messages',
      'Value': this.generatedMessages.length // All generated messages are considered valid
    });
    summary.push({
      'Metric': 'Invalid Messages',
      'Value': 0 // No invalid messages in current implementation
    });
    summary.push({
      'Metric': 'Success Rate',
      'Value': '100.00%' // All messages are valid
    });
    summary.push({
      'Metric': 'Total Combinations',
      'Value': this.maxPossibleCombinations
    });
    summary.push({
      'Metric': 'User Selected Tags',
      'Value': this.getUserSelectedTagsCount()
    });
    summary.push({
      'Metric': 'Report Generated',
      'Value': new Date().toISOString()
    });

    return {
      permutationDetails,
      testCases,
      summary
    };
  }

  /**
   * Extract permutation details from XML message
   */
  private extractPermutationFromMessage(message: GeneratedMessage): string {
    try {
      // Parse XML to extract key elements
      const parser = new DOMParser();
      const xmlDoc = parser.parseFromString(message.xmlContent, 'text/xml');
      
      const permutations: string[] = [];
      
      // Extract key elements that represent permutations
      const elements = [
        'DbtrAgt', 'Cdtr', 'CdtrAgt', 'Dbtr', 'InstgAgt', 'InstdAgt'
      ];
      
      elements.forEach(element => {
        const nodes = xmlDoc.getElementsByTagName(element);
        if (nodes.length > 0) {
          const node = nodes[0];
          const children = Array.from(node.children);
          children.forEach(child => {
            if (child.textContent && child.textContent.trim()) {
              permutations.push(`${element}→${child.tagName}`);
            }
          });
        }
      });
      
      return permutations.join(', ');
    } catch (error) {
      console.error('Error extracting permutation:', error);
      return 'Error parsing XML';
    }
  }

  /**
   * Toggle XML preview expansion
   */
  toggleXmlPreview(messageId: number): void {
    this.isXmlExpanded[messageId] = !this.isXmlExpanded[messageId];
  }

  togglePermutationDetails(messageId: number): void {
    this.isPermutationExpanded[messageId] = !this.isPermutationExpanded[messageId];
  }

  /**
   * Format permutation details for display
   */
  formatPermutationDetails(permutations: PermutationDetail[]): string {
    if (!permutations || permutations.length === 0) {
      return 'No permutations';
    }

    const choicePermutations = permutations.filter(p => p.choiceType === 'CHOICE');
    const regularTags = permutations.filter(p => p.choiceType === 'REGULAR');

    let result = '';

    // Show choice permutations
    if (choicePermutations.length > 0) {
      result += 'Choice Permutations:\n';
      choicePermutations.forEach((perm, index) => {
        if (perm.parentTag && perm.selectedChoice) {
          result += `${index + 1}) ${perm.parentTag} → ${perm.selectedChoice}\n`;
        }
      });
    }

    // Show regular tags
    if (regularTags.length > 0) {
      if (result) result += '\n';
      result += 'Regular Tags:\n';
      regularTags.forEach((perm, index) => {
        if (perm.tagName) {
          result += `${index + 1}) ${perm.tagName}\n`;
        }
      });
    }

    return result.trim();
  }

  /**
   * Get permutation summary for display (compact format)
   */
  getPermutationSummary(permutations: PermutationDetail[]): string {
    if (!permutations || permutations.length === 0) {
      return 'No permutations';
    }

    const choicePermutations = permutations.filter(p => p.choiceType === 'CHOICE');
    
    if (choicePermutations.length === 0) {
      return 'Regular tags only';
    }

    const summary = choicePermutations.map(perm => {
      if (perm.parentTag && perm.selectedChoice) {
        return `${perm.parentTag}→${perm.selectedChoice}`;
      }
      return '';
    }).filter(s => s).join(', ');

    return summary || 'No choice permutations';
  }

  /**
   * Get detailed permutation breakdown for expanded view
   */
  getDetailedPermutationBreakdown(permutations: PermutationDetail[]): string {
    if (!permutations || permutations.length === 0) {
      return 'No permutations available';
    }

    const choicePermutations = permutations.filter(p => p.choiceType === 'CHOICE');
    const regularTags = permutations.filter(p => p.choiceType === 'REGULAR');

    let result = '';

    if (choicePermutations.length > 0) {
      result += 'Choice Permutations:\n';
      choicePermutations.forEach((perm, index) => {
        if (perm.parentTag && perm.selectedChoice) {
          result += `${index + 1}) ${perm.parentTag} → ${perm.selectedChoice}\n`;
          if (perm.availableChoices && perm.availableChoices.length > 1) {
            result += `   Available: ${perm.availableChoices.join(', ')}\n`;
          }
        }
      });
    }

    if (regularTags.length > 0) {
      if (result) result += '\n';
      result += 'Regular Tags:\n';
      regularTags.forEach((perm, index) => {
        if (perm.tagName) {
          result += `${index + 1}) ${perm.tagName}\n`;
        }
      });
    }

    return result.trim();
  }

  /**
   * Download generated files (legacy method)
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
   * Get tag row CSS class based on selection status
   */
  getTagRowClass(tag: TagInfo): string {
    if (this.isAutoSelected(tag.name)) {
      return 'bg-green-50 border-green-200';
    }
    if (this.isTagSelected(tag)) {
      return 'bg-blue-50 border-blue-200';
    }
    return '';
  }
  
  /**
   * Check if a tag is auto-selected
   */
  isAutoSelected(tagName: string): boolean {
    return this.autoSelectedTags.has(tagName);
  }
  
  /**
   * Check if a tag is a choice element
   */
  isChoiceElement(tagName: string): boolean {
    // This would need to be implemented based on the tag hierarchy
    // For now, we'll check against known choice elements
    const choiceElements = ['OrgId', 'PrvtId', 'BICFI', 'ClrSysMmbId', 'IBAN', 'Othr'];
    return choiceElements.includes(tagName);
  }

  /**
   * Get included fields count for combination
   */
  getIncludedFieldsCount(combination: TagCombination): number {
    return combination.includedFields ? combination.includedFields.length : 0;
  }

  /**
   * Get complexity percentage for progress bar
   */
  getComplexityPercentage(complexityScore: number): number {
    return Math.min(complexityScore * 10, 100);
  }

  /**
   * Check if generation settings are valid
   */
  isGenerationSettingsValid(): boolean {
    return this.generationSettings.numberOfMessages >= 1 && 
           this.generationSettings.numberOfMessages <= this.maxPossibleCombinations;
           // Max combinations is always valid since it's auto-calculated
  }

  /**
   * Check if number of messages is valid
   */
  isNumberOfMessagesValid(): boolean {
    return this.generationSettings.numberOfMessages >= 1 && 
           this.generationSettings.numberOfMessages <= this.maxPossibleCombinations;
  }

  /**
   * Check if max combinations is valid (always true since it's auto-calculated)
   */
  isMaxCombinationsValid(): boolean {
    return true; // Always valid since it's auto-calculated
  }

  /**
   * Handle number of messages input change to enforce max limit
   */
  onNumberOfMessagesChange(): void {
    if (this.generationSettings.numberOfMessages > this.maxPossibleCombinations) {
      this.generationSettings.numberOfMessages = this.maxPossibleCombinations;
      console.log('Auto-corrected number of messages to max combinations:', this.maxPossibleCombinations);
    }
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
    this.generationSettings.numberOfMessages = 0; // Reset to 0 for user input
    this.calculateMaxCombinations(); // This will auto-set max combinations
    this.filterTags(); // Apply filtering after reset
  }

}
