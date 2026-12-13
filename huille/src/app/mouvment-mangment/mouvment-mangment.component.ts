import { Component } from '@angular/core';

import { Mouvement } from '../model/mouvment.model';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { MouvementService } from '../services/MouvmentService';
import { AuthService } from '../services/AuthService';
import { ProduitService } from '../services/ProduitService';
import { Produit } from '../model/produit.model';
import { MouvementDTO } from '../model/MouvmentDTO.model';
import { MouvementRequestDTO } from '../model/mouvement-request.model';


@Component({
  selector: 'app-mouvment-mangment',
  templateUrl: './mouvment-mangment.component.html',
  styleUrls: ['./mouvment-mangment.component.css']
})
export class MouvmentMangmentComponent {
  mouvements: MouvementDTO[] = [];
  produits: Produit[] = [];
  mouvementForm: FormGroup;
  editingMouvement: MouvementDTO | null = null;
  message: { text: string; type: 'success' | 'error' } | null = null;
  displayedMouvements: MouvementDTO[] = []; // données filtrées

  startDate: string = '';
  endDate: string = '';

  constructor(
    private fb: FormBuilder,
    private mouvementService: MouvementService,
    public authService: AuthService,
    private produitService: ProduitService
  ) {
   
    this.mouvementForm = this.fb.group({
      idP: [null, Validators.required],
      typeM: ['ENTREE', Validators.required],
      quantiteM: [0, Validators.required]
    });
    
  }

  ngOnInit(): void {
    this.loadProduits();
    this.loadMouvements();


  }

  loadProduits() {
    this.produitService.getProduits().subscribe(data => this.produits = data);
  }

  loadMouvements() {
    this.mouvementService.getAll().subscribe(data => {
      this.mouvements = data;
      this.displayedMouvements = [...this.mouvements];
    });
  }




  submit() {
    const user = this.authService.getCurrentUser();
    if (!user) return this.showMessage('Utilisateur non connecté', 'error');

    const requestDto: MouvementRequestDTO = {
      idP: this.mouvementForm.value.idP,
      idU: user.id,
      typeM: this.mouvementForm.value.typeM,
      quantiteM: this.mouvementForm.value.quantiteM
    };

    if (this.editingMouvement) {
      this.mouvementService.update(this.editingMouvement.idM, requestDto).subscribe({
        next: () => {
          this.showMessage(`Mouvement modifié par ${user.nom}`, 'success');
          this.mouvementForm.reset({ idP: null, typeM: 'ENTREE', quantiteM: 0 });
          this.editingMouvement = null;
          this.loadMouvements();
        },
        error: () => this.showMessage('Erreur lors de la modification', 'error')
      });
    } else {
      this.mouvementService.create(requestDto).subscribe({
        next: () => {
          this.showMessage(`Mouvement ajouté par ${user.nom}`, 'success');
          this.mouvementForm.reset({ idP: null, typeM: 'ENTREE', quantiteM: 0 });
          this.loadMouvements();
        },
        error: () => this.showMessage('Erreur lors de l\'ajout', 'error')
      });
    }
  }
  applyDateFilter() {
    const start = this.startDate ? new Date(this.startDate) : null;
    const end = this.endDate ? new Date(this.endDate) : null;

    this.displayedMouvements = this.mouvements.filter(m => {
      const dateM = new Date(m.dateM);

      if (start && end) {
        // la date du mouvement est entre start et end inclusivement
        return dateM >= start && dateM <= end;
      } else if (start) {
        return dateM >= start;
      } else if (end) {
        return dateM <= end;
      }
      return true; // aucun filtre si start et end vides
    });
  }

  resetFilter() {
    this.startDate = '';
    this.endDate = '';
    this.displayedMouvements = [...this.mouvements];

  }

  showMessage(text: string, type: 'success' | 'error') {
    this.message = { text, type };
    setTimeout(() => this.message = null, 3000);
  }


}