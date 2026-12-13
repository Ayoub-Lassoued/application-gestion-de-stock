import { Component } from '@angular/core';
import { Fornisseur } from '../model/fornisseur.model';
import { FournisseurService } from '../services/FornisseurService';

@Component({
  selector: 'app-fornisseur-management',
  templateUrl: './fornisseur-management.component.html',
  styleUrls: ['./fornisseur-management.component.css']
})
export class FornisseurManagementComponent {
countWithPhone() {
throw new Error('Method not implemented.');
}
countWithEmail() {
throw new Error('Method not implemented.');
}
  fournisseurs: Fornisseur[] = [];

  fournisseur: Fornisseur = {
    nomF: '',
    emailf: '',
    adresseF: '',
    telf: 0
  };
  selectedFournisseur?: Fornisseur;
  searchText: string = '';

  constructor(private fournisseurService: FournisseurService) { }

  ngOnInit(): void {
    this.loadFournisseurs();
  }

  loadFournisseurs() {
    this.fournisseurService.getAll().subscribe({
      next: data => this.fournisseurs = data,
      error: err => console.error(err)
    });
  }
  edit(f: Fornisseur) {
    this.selectedFournisseur = { ...f };
    this.fournisseur = { ...f };
  }
  update() {
    if (!this.selectedFournisseur) return;

    this.fournisseurService.update(this.selectedFournisseur.idF!, this.fournisseur)
      .subscribe({
        next: () => {
          this.loadFournisseurs();
          this.resetForm();
          this.selectedFournisseur = undefined;
        },
        error: err => console.error(err)
      });
  }

  save() {
    this.fournisseurService.add(this.fournisseur).subscribe({
      next: () => {
        this.loadFournisseurs();
        this.resetForm();
      },
      error: err => console.error(err)
    });
  }

  delete(id?: number) {
    if (!id) return;

    this.fournisseurService.delete(id).subscribe({
      next: () => this.loadFournisseurs(),
      error: err => console.error(err)
    });
  }

  resetForm() {
    this.fournisseur = {
      nomF: '',
      emailf: '',
      adresseF: '',
      telf: 0
    };
    this.selectedFournisseur = undefined
  }
  get filteredFournisseurs() {
    if (!this.searchText) return this.fournisseurs;
    return this.fournisseurs.filter(f =>
      f.nomF.toLowerCase().includes(this.searchText.toLowerCase()) ||
      f.emailf.toLowerCase().includes(this.searchText.toLowerCase())
    );
  }

}
