import { Component, inject, OnInit, signal, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { ApiConfiguration } from '../../../core/api/api-configuration';
import { addDestination, addDestination1, deleteDestination, getAll, getAllDestinations } from '../../../core/api/functions';
import { DestinationRequestDto, FlatDestinationDto } from '../../../core/api/models';

export interface TravelSuggestion {
  country: string;
  capital: string;
  region: string;
  population: number;
  currency: string;
  flag: string;
}

export interface DestinationRequest {
  country: string;
  capital: string;
  region: string;
  population: number;
  currency: string;
  flag: string;
}

export interface PaginatedResponse<T> {
  content: T[];
  totalElements: number;
  totalPages: number;
  isLast: boolean;
}

export interface ApiResponse<T> {
  success: boolean;
  message: string;
  status: number;
  data: T;
  timestamp: string;
}

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-dashboard.component.html',
  styleUrl: './admin-dashboard.component.css'
})
export class AdminDashboardComponent implements OnInit {
  private http = inject(HttpClient);
  private config = inject(ApiConfiguration);

  // State management using signals
  suggestions = signal<FlatDestinationDto[]>([]);
  selectedSuggestions = signal<Set<number>>(new Set());
  currentPage = signal<number>(0);
  pageSize = signal<number>(10);
  totalElements = signal<number>(0);
  totalPages = signal<number>(0);
  isLoading = signal<boolean>(false);

  successMessage = signal<string | null>(null);
  errorMessage = signal<string | null>(null);

  currentView = signal<'EXTERNAL' | 'INTERNAL'>('EXTERNAL');

  hasNextPage = computed(() => this.currentPage() < this.totalPages() - 1);
  hasPreviousPage = computed(() => this.currentPage() > 0);
  pageNumbers = computed(() => {
    const total = this.totalPages();
    const current = this.currentPage();
    const pages: number[] = [];

    const start = Math.max(0, current - 2);
    const end = Math.min(total - 1, current + 2);

    for (let i = start; i <= end; i++) {
      pages.push(i);
    }

    return pages;
  });

  ngOnInit(): void {
    this.loadExternalData();
  }

  /**
   * GET /api/admin/external-data/all
   */
  loadExternalData(): void {
    this.currentView.set('EXTERNAL');
    this.isLoading.set(true);
    this.errorMessage.set(null);

    getAll(this.http, this.config.rootUrl, {
      pageable: { page: this.currentPage(), size: this.pageSize() }
    }).subscribe({
      next: (response) => {
        const data = response.body.data;
        if (data) {
          this.suggestions.set(data.content || []);
          this.totalElements.set(data.totalElements || 0);
          this.totalPages.set(data.totalPages || 0);
        }
        this.isLoading.set(false);
      },
      error: (error) => {
        this.errorMessage.set('Error fetching suggestions. Ensure your token is valid.');
        this.isLoading.set(false);
      }
    });
  }

  /**
 * GET /api/destinations
 */
loadInternalDestinations(): void {
  this.currentView.set('INTERNAL');
  this.isLoading.set(true);
  this.errorMessage.set(null);

  getAllDestinations(this.http, this.config.rootUrl!, {
    pageable: { page: this.currentPage(), size: this.pageSize() }
  }).subscribe({
    next: (res) => {
      const data = res.body.data;
      if (data) {
        this.suggestions.set(data.content || []);
        this.totalElements.set(data.totalElements || 0);
        this.totalPages.set(data.totalPages || 0);
      }
      this.isLoading.set(false);
    },
    error: () => {
      this.errorMessage.set('Error fetching internal destinations.');
      this.isLoading.set(false);
    }
  });
}

  /**
   * POST /api/admin/destinations
   */
  onSave(index: number): void {
    const item = this.suggestions()[index];

    const body: DestinationRequestDto = {
      country: item.country ?? '',
      capital: item.capital ?? '',
      region: item.region ?? '',
      population: item.population ?? 0,
      currency: item.currency ?? '',
      flag: item.flag ?? ''
    }

    addDestination(this.http, this.config.rootUrl, { body }).subscribe({
      next: () => this.showSuccess('Destination saved successfully!'),
      error: () => this.errorMessage.set('Failed to save destination.')
    });
  }

  /**
   * POST /api/admin/destinations/bulk
   */
  onBulkSave(): void {
    const selectedItems: DestinationRequestDto[] = Array.from(this.selectedSuggestions())
      .map(index => {
        const item = this.suggestions()[index];
        return {
          country: item.country ?? '',
          capital: item.capital ?? '',
          region: item.region ?? '',
          population: item.population ?? 0,
          currency: item.currency ?? '',
          flag: item.flag ?? ''
        };
      });

      if (selectedItems.length === 0) return;

    addDestination1(this.http, this.config.rootUrl, {
      body: selectedItems
    }).subscribe({
      next: () => {
        this.showSuccess(`Saved ${selectedItems.length} items!`);
        this.selectedSuggestions.set(new Set());
      },
      error: () => this.errorMessage.set('Bulk save failed.')
    });
  }

  /**
   * DELETE /api/admin/destinations/{id}
   */
  onDelete(id: number): void {
    if (!confirm('Permanently delete this destination?')) return;

    deleteDestination(this.http, this.config.rootUrl, { id }).subscribe({
      next: () => {
        this.showSuccess('Deleted successfully.');
        this.loadInternalDestinations();
      },
      error: () => this.errorMessage.set('Delete operation failed.')
    });
  }

  /**
   * Toggles selection of a suggestion for bulk operations
   */
  toggleSelection(index: number): void {
    const selected = new Set(this.selectedSuggestions());
    if (selected.has(index)) {
      selected.delete(index);
    } else {
      selected.add(index);
    }
    this.selectedSuggestions.set(selected);
  }

  private showSuccess(msg: string) {
    this.successMessage.set(msg);
    setTimeout(() => this.successMessage.set(null), 3000);
  }

  /**
   * Toggles all suggestions selection
   */
  toggleSelectAll(): void {
    const current = this.selectedSuggestions();
    if (current.size === this.suggestions().length) {
      this.selectedSuggestions.set(new Set());
    } else {
      this.selectedSuggestions.set(new Set(this.suggestions().keys()));
    }
  }

  /**
   * Checks if all suggestions are selected
   */
  isAllSelected(): boolean {
    return this.selectedSuggestions().size === this.suggestions().length && this.suggestions().length > 0;
  }

  /**
   * Checks if a suggestion is selected
   */
  isSelected(index: number): boolean {
    return this.selectedSuggestions().has(index);
  }

  /**
   * Navigates to a specific page
   */
  goToPage(page: number): void {
    if (page >= 0 && page < this.totalPages()) {
      this.currentPage.set(page);
      this.loadExternalData();
    }
  }

  /**
   * Navigates to the next page
   */
  nextPage(): void {
    if (this.hasNextPage()) {
      this.currentPage.update(p => p + 1);
      this.loadExternalData();
    }
  }

  /**
   * Navigates to the previous page
   */
  previousPage(): void {
    if (this.hasPreviousPage()) {
      this.currentPage.update(p => p - 1);
      this.loadExternalData();
    }
  }

  /**
   * Formats population number with commas
   */
  formatPopulation(population: number | undefined | null): string {
    const value = population ?? 0;
    return value.toLocaleString('en-US');
  }
}
