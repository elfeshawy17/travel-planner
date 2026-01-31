import { Component, inject, signal } from '@angular/core';
import { RouterOutlet, Router, NavigationEnd } from '@angular/router';
import { NavbarComponent } from './core/components/navbar/navbar.component';
import { AuthService } from './core/auth/authService';
import { CommonModule } from '@angular/common';
import { filter } from 'rxjs';

@Component({
  selector: 'app-root',
  imports: [RouterOutlet, NavbarComponent, CommonModule],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected readonly title = signal('travel-planner-ui');
  private authService = inject(AuthService);
  private router = inject(Router);
  
  showNavbar = signal(false);

  constructor() {
    // Check initial route
    this.updateNavbarVisibility();
    
    // Update on route changes
    this.router.events
      .pipe(filter(event => event instanceof NavigationEnd))
      .subscribe(() => {
        this.updateNavbarVisibility();
      });
  }

  private updateNavbarVisibility(): void {
    const currentUrl = this.router.url;
    const isLoggedIn = this.authService.isLoggedIn();
    const isAuthPage = currentUrl === '/login' || currentUrl === '/register' || currentUrl === '/' || currentUrl === '/unauthorized';
    
    this.showNavbar.set(isLoggedIn && !isAuthPage);
  }
}
