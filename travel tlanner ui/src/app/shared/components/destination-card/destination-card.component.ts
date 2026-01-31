import { Component, EventEmitter, Input, Output } from '@angular/core';
import { DestinationResponseDto } from '../../../core/api/models/destination-response-dto';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-destination-card',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './destination-card.component.html',
  styleUrl: './destination-card.component.css'
})
export class DestinationCardComponent {
  @Input() data!: DestinationResponseDto;
  @Input() showAddButton: boolean = true;
  @Output() addToWishlist = new EventEmitter<number>();

  onAddToWishlist(): void {
    if (this.data.id) {
      this.addToWishlist.emit(this.data.id);
    }
  }

  formatPopulation(population?: number): string {
    return population ? population.toLocaleString() : 'N/A';
  }
}
