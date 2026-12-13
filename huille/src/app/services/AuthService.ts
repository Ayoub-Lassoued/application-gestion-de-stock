import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { User } from '../model/user.model';


@Injectable({
    providedIn: 'root'
})
export class AuthService {

    private baseUrl = 'http://localhost:8080/users'; 

    constructor(private http: HttpClient) { }

    login(user: User): Observable<User> {
        return this.http.post<User>(`${this.baseUrl}/login`, user);
    }
    saveUser(user: User) {
        localStorage.setItem('user', JSON.stringify(user));
    }
    getUsers(): Observable<User[]> {
        return this.http.get<User[]>(this.baseUrl);
    }

    addUser(user: User): Observable<User> {
        return this.http.post<User>(this.baseUrl, user);
    }

    updateUser(id: number, user: User): Observable<User> {
        return this.http.put<User>(`${this.baseUrl}/${id}`, user);
    }

    deleteUser(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }
    logout() {
        localStorage.removeItem('user');
    }

    isLoggedIn(): boolean {
        return !!localStorage.getItem('user');
    }
    getCurrentUser(): { id: number; nom: string; role: string } | null {
        const userStr = localStorage.getItem('user');
        if (!userStr) return null;

        const user = JSON.parse(userStr);
        return {
            id: Number(user.id),
            nom: user.nom,
            role: user.role 
        };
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
