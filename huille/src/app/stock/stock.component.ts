import { Component } from '@angular/core';
import { Stock } from '../model/stock.model';

import { Produit } from '../model/produit.model';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { ProduitService } from '../services/ProduitService';
import { HttpClient } from '@angular/common/http';
import { StockService } from '../services/StockService';
interface ProduitStockDTO {
  idP: number;
  nomP: string;
  desP: string;
  prixP: number;
  seuilMin: number;
  imageP: string;
  quantiteS: number;
  status: string;
  newStock?: number;
}
@Component({
  selector: 'app-stock',
  templateUrl: './stock.component.html',
  styleUrls: ['./stock.component.css']
})
export class StockComponent {

  produits: ProduitStockDTO[] = [];
  message: { text: string, type: 'success' | 'error' } | null = null;
  quantiteAAjouter: { [key: number]: number } = {};

  constructor(private stockService: StockService) { }

  ngOnInit(): void {
    this.loadStocks();
  }

  loadStocks() {
    this.stockService.getAll().subscribe({
      next: (data) => this.produits = data,
      error: (err) => this.showMessage('Erreur lors du chargement des stocks', 'error')
    });
  }
  ajouterQuantite(produitId: number): void {
    const quantite = this.quantiteAAjouter[produitId];

    if (quantite <= 0) {
      this.showMessage('La quantité doit être supérieure à 0', 'error');
      return;
    }

    this.stockService.addQuantite(produitId, quantite).subscribe({
      next: (response) => {
        // Mettre à jour la quantité affichée
        const produit = this.produits.find(p => p.idP === produitId);
        if (produit) {
          produit.quantiteS = response.quantiteS;
          // Mettre à jour le status si nécessaire
          this.updateStatus(produit);
        }

        // Réinitialiser la quantité à ajouter
        this.quantiteAAjouter[produitId] = 0;

        this.showMessage(`Quantité ajoutée avec succès pour ${produit?.nomP}`, 'success');
      },
      error: (error) => {
        console.error('Erreur lors de l\'ajout de quantité', error);
        this.showMessage('Erreur lors de l\'ajout de quantité', 'error');
      }
    });
  }
  private updateStatus(produit: ProduitStockDTO): void {
    if (produit.quantiteS === 0) {
      produit.status = 'RUPTURE';
    } else if (produit.quantiteS <= produit.seuilMin) {
      produit.status = 'ALERTE';
    } else {
      produit.status = 'OK';
    }
  }


  showMessage(text: string, type: 'success' | 'error') {
    this.message = { text, type };
    setTimeout(() => this.message = null, 3000);
  }


}



