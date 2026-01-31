import { Component, inject, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { DestinationResponseDto } from '../../../core/api/models/destination-response-dto';
import { DestinationCardComponent } from '../../../shared/components/destination-card/destination-card.component';
import { HttpClient } from '@angular/common/http';
import { ApiConfiguration } from '../../../core/api/api-configuration';
import { addToWishlist, getAllDestinations, getWishlist, search } from '../../../core/api/functions';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule, DestinationCardComponent],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent implements OnInit {
  private http = inject(HttpClient);
  private config = inject(ApiConfiguration);

  destinations: DestinationResponseDto[] = [];
  wishlist: DestinationResponseDto[] = [];
  searchQuery: string = '';
  viewMode: 'browse' | 'wishlist' = 'browse';

  ngOnInit(): void {
    this.loadDestinations();
  }

  get displayedDestinations(): DestinationResponseDto[] {
    return this.viewMode === 'browse' ? this.destinations : this.wishlist;
  }

  setViewMode(mode: 'browse' | 'wishlist'): void {
    this.viewMode = mode;
    if (mode === 'wishlist') {
      this.loadWishlist();
    } else {
      this.loadDestinations();
    }
  }

  loadDestinations(): void {
    getAllDestinations(this.http, this.config.rootUrl!, {
      pageable: { page: 0, size: 10 }
    }).subscribe({
      next: (res) => {
        this.destinations = res.body.data?.content || [];
      }
    });
  }

  searchDestinations(query: string): void {
    search(this.http, this.config.rootUrl!, {
      query: query,
      pageable: { page: 0, size: 10 }
    }).subscribe({
      next: (res) => {
        this.destinations = res.body.data?.content || [];
      }
    });
  }

  loadWishlist(): void {
    getWishlist(this.http, this.config.rootUrl!).subscribe({
      next: (res) => {
        this.wishlist = Array.from(res.body.data || []);
      }
    });
  }

  handleWishlistAction(id: number): void {
    addToWishlist(this.http, this.config.rootUrl!, {
      destinationId: id
    }).subscribe({
      next: () => {
        alert('Added to wishlist!');
        this.loadWishlist();
      },
      error: (err) => console.error('Wishlist error', err)
    });
  }

  onSearchChange(): void {
    if (this.searchQuery.trim()) {
      this.searchDestinations(this.searchQuery);
    } else {
      this.loadDestinations();
    }
  }
}
