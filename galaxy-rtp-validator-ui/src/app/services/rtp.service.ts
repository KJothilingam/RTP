import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

export interface GenerateRtpRequest {
  numberOfFiles: number;
  messageType: string;
  typeOfPayments?: string;
  optionalTags?: string;
}

export interface ValidateRtpRequest {
  xmlContent: string;
  messageType?: string;
}

export interface ValidationResult {
  isValid: boolean;
  messageType?: string;
  schemaErrors?: string[];
  businessRuleErrors?: string[];
  warnings?: Array<{
    message: string;
    location?: string;
  }>;
}

export interface ValidationResultItem {
  messageId: string;
  isValid: boolean;
  validationSummary: string;
  validationResult: ValidationResult;
}

export interface RtpResponse {
  success: boolean;
  message?: string;
  messages?: string[];
  validationResults?: ValidationResultItem[];
  validationResult?: ValidationResult;
  errors?: string[];
  metadata?: any;
}

// Tag-based generation interfaces
export interface TagBasedGenerateRequest {
  numberOfFiles: number;
  numberOfMessages?: number; // Add this for backend compatibility
  messageType: string;
  typeOfPayments?: string;
  optionalTags?: string;
  selectedTags?: string[];
  generationSettings?: {
    numberOfMessages: number;
    maxCombinations: number;
  };
}

export interface TagInfo {
  name: string;
  description: string;
  type: 'MANDATORY' | 'OPTIONAL' | 'CONDITIONAL';
  category: string;
  dataType: string;
  allowedValues?: string[];
  fieldName?: string;
  fieldType?: string;
}

export interface TagBasedResponse {
  success: boolean;
  message?: string;
  messages?: string[];
  filePaths?: string[];
  totalMessages?: number;
  statistics?: {
    validMessages: number;
    totalCombinations: number;
    totalMessages?: number;
    uniqueCombinations?: number;
    totalTags?: number;
  };
  generatedMessages?: Array<{
    xml: string;
    valid: boolean;
    generatedAt: Date;
    combination?: {
      description: string;
      complexityScore: number;
    };
    validationErrors?: string[];
  }>;
  errorMessage?: string;
  error?: string;
}

export interface TagRegistryResponse {
  success: boolean;
  tags: TagInfo[];
  categories: string[];
  statistics: {
    totalTags: number;
    mandatoryTags: number;
    optionalTags: number;
    conditionalTags: number;
  };
}

@Injectable({
  providedIn: 'root'
})
export class RtpService {
  private apiUrl = '/rtp-message';

  constructor(private http: HttpClient) { }

  // Legacy methods for backward compatibility
  generateRtpMessages(request: GenerateRtpRequest): Observable<RtpResponse> {
    return this.http.post<RtpResponse>(`${this.apiUrl}/rtp/messages`, request);
  }

  validateRtpMessage(request: ValidateRtpRequest): Observable<RtpResponse> {
    return this.http.post<RtpResponse>(`${this.apiUrl}/rtp/validate`, request);
  }

  getHealth(): Observable<string> {
    return this.http.get<string>(`${this.apiUrl}/actuator/health`);
  }

  getSupportedMessageTypes(): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/rtp/supported-messages`);
  }

  // New tag-based generation methods
  generateTagBasedMessages(request: TagBasedGenerateRequest): Observable<TagBasedResponse> {
    return this.http.post<TagBasedResponse>(`/rtp-message/rtp/tag-based/generate-multiple`, request);
  }

  getTagRegistry(): Observable<TagRegistryResponse> {
    return this.http.get<TagRegistryResponse>(`/rtp-message/rtp/tag-based/registry`);
  }

  getAvailableTags(): Observable<TagInfo[]> {
    return this.http.get<TagInfo[]>(`/rtp-message/rtp/tag-based/tags`);
  }

  getTagCategories(): Observable<string[]> {
    return this.http.get<string[]>(`/rtp-message/rtp/tag-based/categories`);
  }

  getTagInfo(tagName: string): Observable<TagInfo> {
    return this.http.get<TagInfo>(`/rtp-message/rtp/tag-based/tags/${tagName}`);
  }

  previewTagCombinations(request: { selectedTags: string[] }): Observable<{
    success: boolean;
    combinations: Array<{
      description: string;
      includedFields: string[];
      complexityScore: number;
      tags: string[];
    }>;
  }> {
    return this.http.post<{
      success: boolean;
      combinations: Array<{
        description: string;
        includedFields: string[];
        complexityScore: number;
        tags: string[];
      }>;
    }>(`/rtp-message/rtp/tag-based/preview`, request);
  }

  getMaxCombinations(request: { selectedTags: string[] }): Observable<{
    success: boolean;
    maxCombinations: number;
    selectedTags: string[];
    calculatedAt: string;
  }> {
    return this.http.post<{
      success: boolean;
      maxCombinations: number;
      selectedTags: string[];
      calculatedAt: string;
    }>(`/rtp-message/rtp/tag-based/max-combinations`, request);
  }

  // Enhanced validation methods
  validateWithTags(request: ValidateRtpRequest & { selectedTags?: string[] }): Observable<RtpResponse> {
    return this.http.post<RtpResponse>(`${this.apiUrl}/tag-based/validate`, request);
  }

  // Statistics and analytics
  getGenerationStatistics(): Observable<{
    totalMessages: number;
    validMessages: number;
    invalidMessages: number;
    successRate: number;
    mostUsedTags: Array<{ tag: string; count: number }>;
    recentActivity: Array<{
      timestamp: Date;
      action: string;
      details: string;
    }>;
  }> {
    return this.http.get<{
      totalMessages: number;
      validMessages: number;
      invalidMessages: number;
      successRate: number;
      mostUsedTags: Array<{ tag: string; count: number }>;
      recentActivity: Array<{
        timestamp: Date;
        action: string;
        details: string;
      }>;
    }>(`${this.apiUrl}/tag-based/statistics`);
  }

  // Enhanced hierarchical field selection methods
  getTagHierarchy(): Observable<{
    success: boolean;
    hierarchy: any;
    generatedAt: string;
  }> {
    return this.http.get<{
      success: boolean;
      hierarchy: any;
      generatedAt: string;
    }>(`/rtp-message/rtp/tag-based/hierarchy`);
  }

  processFieldSelection(request: { selectedTags: string[] }): Observable<{
    success: boolean;
    originalSelection: string[];
    processedSelection: string[];
    autoSelected: string[];
    validation: any;
    generatedAt: string;
  }> {
    return this.http.post<{
      success: boolean;
      originalSelection: string[];
      processedSelection: string[];
      autoSelected: string[];
      validation: any;
      generatedAt: string;
    }>(`/rtp-message/rtp/tag-based/process-selection`, request);
  }

  getAutoSelectedFields(tagName: string): Observable<{
    success: boolean;
    selectedTag: string;
    autoSelected: string[];
    count: number;
    generatedAt: string;
  }> {
    return this.http.get<{
      success: boolean;
      selectedTag: string;
      autoSelected: string[];
      count: number;
      generatedAt: string;
    }>(`/rtp-message/rtp/tag-based/auto-select/${tagName}`);
  }

  // File operations
  downloadGeneratedFiles(filePaths: string[]): Observable<Blob> {
    return this.http.post(`${this.apiUrl}/tag-based/download`, { filePaths }, {
      responseType: 'blob'
    });
  }

  downloadSingleFile(filePath: string): Observable<Blob> {
    return this.http.get(`${this.apiUrl}/tag-based/download/${encodeURIComponent(filePath)}`, {
      responseType: 'blob'
    });
  }

  // Template and preset management
  saveGenerationTemplate(template: {
    name: string;
    description: string;
    selectedTags: string[];
    generationSettings: any;
  }): Observable<{ success: boolean; templateId: string }> {
    return this.http.post<{ success: boolean; templateId: string }>(`${this.apiUrl}/tag-based/templates`, template);
  }

  getGenerationTemplates(): Observable<Array<{
    id: string;
    name: string;
    description: string;
    selectedTags: string[];
    generationSettings: any;
    createdAt: Date;
  }>> {
    return this.http.get<Array<{
      id: string;
      name: string;
      description: string;
      selectedTags: string[];
      generationSettings: any;
      createdAt: Date;
    }>>(`${this.apiUrl}/tag-based/templates`);
  }

  loadGenerationTemplate(templateId: string): Observable<{
    success: boolean;
    template: {
      name: string;
      description: string;
      selectedTags: string[];
      generationSettings: any;
    };
  }> {
    return this.http.get<{
      success: boolean;
      template: {
        name: string;
        description: string;
        selectedTags: string[];
        generationSettings: any;
      };
    }>(`${this.apiUrl}/tag-based/templates/${templateId}`);
  }
}
