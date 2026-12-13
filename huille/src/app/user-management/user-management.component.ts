import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { User } from '../model/user.model';
import { AuthService } from '../services/AuthService';

@Component({
  selector: 'app-user-management',
  templateUrl: './user-management.component.html',
  styleUrls: ['./user-management.component.css']
})
export class UserManagementComponent {
  users: User[] = [];
  newUser: User = { nom: '', adress: '', motpass: '', role: '' };
  editUser: User | null = null;
  isLoading: boolean = true;
  searchText: string = '';

  constructor(private auth: AuthService, private router: Router) { }

  ngOnInit(): void {
    this.loadUsers();
  }

  loadUsers() {
    this.isLoading = true;
    this.auth.getUsers().subscribe({
      next: res => {
        this.users = res;
        this.isLoading = false;
      },
      error: err => {
        console.error(err);
        this.isLoading = false;
      }
    });
  }

  addUser() {
    if (!this.newUser.nom || !this.newUser.adress || !this.newUser.motpass || !this.newUser.role) return;
    this.auth.addUser(this.newUser).subscribe({
      next: res => {
        this.users.push(res);
        this.newUser = { nom: '', adress: '', motpass: '', role: '' };
      },
      error: err => console.error('Erreur addUser:', err)
    });
  }

  startEdit(user: User) {
    this.editUser = { ...user };
  }

  updateUser() {
    if (!this.editUser) return;
    this.auth.updateUser(this.editUser.id!, this.editUser).subscribe({
      next: () => {
        this.loadUsers();
        this.editUser = null;
      },
      error: err => console.error(err)
    });
  }

  cancelEdit() {
    this.editUser = null;
  }

  deleteUser(id: number) {
    if (confirm('Voulez-vous vraiment supprimer cet utilisateur ?')) {
      this.auth.deleteUser(id).subscribe({
        next: () => this.loadUsers(),
        error: err => console.error(err)
      });
    }
  }

  logout() {
    this.auth.logout();
    this.router.navigate(['/login']);
  }

  refreshUsers() {
    this.loadUsers();
  }


  filteredUsers(): User[] {
    if (!this.searchText) return this.users;
    const text = this.searchText.toLowerCase();
    return this.users.filter(u =>
      u.nom?.toLowerCase().includes(text) ||
      u.adress.toLowerCase().includes(text) ||
      u.role?.toLowerCase().includes(text)
    );
  }


  get totallUsers(): number {
    return this.users.filter(u => u.role === 'User').length;
  }

  get totalAdmins(): number {
    return this.users.filter(u => u.role === 'Admin').length;
  }

}

