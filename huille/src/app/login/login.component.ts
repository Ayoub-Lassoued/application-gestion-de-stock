import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { User } from '../model/user.model';
import { AuthService } from '../services/AuthService';
;

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent {

  user: User = { adress: '', motpass: '' };
  errorMessage: string = '';
  showPassword: boolean = false;

  isLoading: boolean = false;

  constructor(private Auth: AuthService, private router: Router) { }

  login() {
    this.isLoading = true;

    this.Auth.login(this.user).subscribe({
      next: (res) => {
        this.isLoading = false;

        if (res) {
          this.Auth.saveUser(res);

          if (res.role === 'Admin') {
            this.router.navigate(['/dashbord']);
          }
          else if (res.role === 'User') {
            this.router.navigate(['/mouvmentMangment']);
          }
        }
      },
      error: () => {
        this.isLoading = false;
        this.errorMessage = 'Adresse ou mot de passe incorrect';
      }
    });
  }

  getRole(): string | null {
    const user = localStorage.getItem('user');
    return user ? JSON.parse(user).role : null;
  }

  isAdmin(): boolean {
    return this.getRole() === 'Admin';
  }

  isUser(): boolean {
    return this.getRole() === 'User';
  }


}
