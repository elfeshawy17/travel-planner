import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, Validators, FormBuilder } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { login } from '../../core/api/functions';
import { HttpClient } from '@angular/common/http';
import { ApiConfiguration } from '../../core/api/api-configuration';
import { AuthService } from '../../core/auth/authService';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {
  private fb = inject(FormBuilder);
  private authService = inject(AuthService);
  private router = inject(Router);
  private http = inject(HttpClient);
  private config = inject(ApiConfiguration);

  loginForm = this.fb.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required]]
  });

  errorMessage: string | null = null;
  isLoading = false;

  get email() {
    return this.loginForm.get('email');
  }

  get password() {
    return this.loginForm.get('password');
  }

  onSubmit() {
    if (this.loginForm.invalid) return;

    this.isLoading = true;
    this.errorMessage = null;
    this.loginForm.disable();

    login(this.http, this.config.rootUrl!, {
      body: {
        email: this.loginForm.value.email!,
        password: this.loginForm.value.password!
      }
    }).subscribe({
      next: (res) => {
        const authData = res.body?.data;

        if (authData && authData.accessToken) {
          this.authService.setSession(
            authData.accessToken,
            authData.refreshToken!,
            authData.role!
          );

          const targetRoute = authData.role === 'ADMIN' ? '/admin' : '/dashboard';
          this.router.navigate([targetRoute]);
        } else {
          this.errorMessage = 'Unexpected response format from server.';
          this.resetForm();
        }
      },
      error: (err) => {
        this.errorMessage = 'Invalid email or password. Please try again.';
        this.resetForm();
      }
    });
  }

  private resetForm() {
    this.isLoading = false;
    this.loginForm.enable();
  }
}
