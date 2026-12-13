import { Injectable } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivate, Router } from '@angular/router';
import { AuthService } from '../services/AuthService';

@Injectable({
    providedIn: 'root'
})
export class AuthGuard implements CanActivate {

    constructor(private auth: AuthService, private router: Router) { }

    canActivate(route: ActivatedRouteSnapshot): boolean {
        if (!this.auth.isLoggedIn()) {
            this.router.navigate(['/login']);
            return false;
        }

        const expectedRole = route.data['role']; 
        const user = this.auth.getCurrentUser();

        if (expectedRole && (!user || user.role !== expectedRole)) {
            this.router.navigate(['/']); 
            return false;
        }

        return true; 
    }

}
