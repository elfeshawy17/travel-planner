import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormGroup, FormControl, Validators } from '@angular/forms';
import { Router, RouterModule } from '@angular/router';
import { register } from '../../core/api/functions';
import { HttpClient } from '@angular/common/http';
import { ApiConfiguration } from '../../core/api/api-configuration';

@Component({
  selector: 'app-register',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, RouterModule],
  templateUrl: './register.component.html',
  styleUrl: './register.component.css'
})
export class RegisterComponent {
  private http = inject(HttpClient);
  private config = inject(ApiConfiguration);
  private router = inject(Router);

  registerForm: FormGroup;

  constructor() {
    this.registerForm = new FormGroup({
      name: new FormControl('', [
        Validators.required,
        Validators.minLength(1)
      ]),
      email: new FormControl('', [
        Validators.required,
        Validators.email,
        Validators.minLength(1)
      ]),
      password: new FormControl('', [
        Validators.required,
        Validators.minLength(5),
        Validators.maxLength(32)
      ])
    });
  }

  get name() {
    return this.registerForm.get('name');
  }

  get email() {
    return this.registerForm.get('email');
  }

  get password() {
    return this.registerForm.get('password');
  }

  errorMessage: string | null = null;
  isLoading = false;

  onSubmit(): void {
    if (this.registerForm.valid) {
      this.isLoading = true;

      this.registerForm.disable();

      register(this.http, this.config.rootUrl!, {
        body: {
          name: this.registerForm.value.name!,
          email: this.registerForm.value.email!,
          password: this.registerForm.value.password!
        }
      }).subscribe({
        next: () => {
          this.isLoading = false;
          this.registerForm.enable();
          this.router.navigate(['/login']);
        },
        error: (err) => {
          this.isLoading = false;
          this.errorMessage = "Registration failed. Email might already be in use.";
          this.registerForm.enable();
        }
      });
    }
  }
}
