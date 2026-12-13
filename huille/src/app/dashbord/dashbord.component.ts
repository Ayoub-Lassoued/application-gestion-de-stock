import { Component, OnInit } from '@angular/core';
import { AuthService } from '../services/AuthService';
import { Router } from '@angular/router';




interface Mouvement {
  produit: string;
  quantite: number;
  date: Date;
}
@Component({
  selector: 'app-dashbord',
  templateUrl: './dashbord.component.html',
  styleUrls: ['./dashbord.component.css']
})

export class DashbordComponent implements OnInit {

  mouvements: Mouvement[] = [];

  constructor(public auth: AuthService, private router: Router) { }

  ngOnInit(): void {
    // Exemple de données statiques pour test

  }

  logout() {
    this.auth.logout();
    this.router.navigate(['/login']);
  }
  



}
