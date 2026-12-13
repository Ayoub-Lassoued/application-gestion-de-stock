import { Component, OnInit } from '@angular/core';
import { ProduitService } from '../services/ProduitService';
import { Produit } from '../model/produit.model';
import { Fornisseur } from '../model/fornisseur.model';
import { FournisseurService } from '../services/FornisseurService';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';

@Component({
  selector: 'app-produit-management',
  templateUrl: './produit-management.component.html',
  styleUrls: ['./produit-management.component.css']
})
export class ProduitManagementComponent implements OnInit {

  produits: Produit[] = [];
  fournisseurs: Fornisseur[] = [];
  produitForm!: FormGroup;
  editingProduitId?: number;
  selectedFile?: File;
  imagePreview?: string;
  searchText: string = '';

  constructor(
    private produitService: ProduitService,
    private fournisseurService: FournisseurService,
    private fb: FormBuilder
  ) { }

  ngOnInit(): void {
    this.produitForm = this.fb.group({
      nomP: ['', Validators.required],
      desP: ['', Validators.required],
      prixP: [0, [Validators.required, Validators.min(0)]],
      seuilMin: [0, [Validators.required, Validators.min(0)]],
      imageP: [''],
      fournisseurId: [null]
    });

    this.loadFournisseurs();
    this.loadProduits();
  }

  loadFournisseurs(): void {
    this.fournisseurService.getAll().subscribe({
      next: data => this.fournisseurs = data,
      error: err => console.error(err)
    });
  }

  loadProduits(): void {
    this.produitService.getProduits().subscribe({
      next: data => this.produits = data,
      error: err => console.error(err)
    });
  }

  editProduit(produit: Produit): void {
    this.editingProduitId = produit.idP;
    this.produitForm.patchValue({
      nomP: produit.nomP,
      desP: produit.desP,
      prixP: produit.prixP,
      seuilMin: produit.seuilMin,
      imageP: produit.imageP,

    });
    this.imagePreview = produit.imageP ? 'http://localhost:8080/' + produit.imageP : undefined;
    this.selectedFile = undefined; // réinitialiser pour éviter conflit
  }

  cancelEdit(): void {
    this.editingProduitId = undefined;
    this.produitForm.reset({ fournisseurId: null });
    this.selectedFile = undefined;
    this.imagePreview = undefined;
  }

  onFileSelected(event: any): void {
    const file = event.target.files?.[0];
    if (!file) {
      this.selectedFile = undefined;
      this.imagePreview = undefined;
      return;
    }

    this.selectedFile = file;

    const reader = new FileReader();
    reader.onload = () => {
      this.imagePreview = reader.result as string;
    };
    reader.onerror = err => {
      console.error('Erreur lecture fichier', err);
      this.imagePreview = undefined;
    };

    reader.readAsDataURL(file);
  }

  private uploadAndGetFilename(): Promise<string | undefined> {
    if (!this.selectedFile) return Promise.resolve(this.produitForm.value.imageP);

    return this.produitService.uploadImage(this.selectedFile).toPromise()
      .then(res => res?.filename)
      .catch(err => {
        console.error('Upload échoué', err);
        return this.produitForm.value.imageP;
      });
  }

  async onSubmit(): Promise<void> {
    if (this.produitForm.invalid) return;

    const filename = await this.uploadAndGetFilename();
    const produitData: Produit = {
      ...this.produitForm.value,
      imageP: filename ?? ''
    };

    if (this.editingProduitId) {
      this.produitService.updateProduit(this.editingProduitId, produitData).subscribe({
        next: () => {
          this.loadProduits();
          this.cancelEdit();
        },
        error: err => console.error(err)
      });
    } else {
      this.produitService.createProduit(produitData).subscribe({
        next: () => {
          this.loadProduits();
          this.cancelEdit();
        },
        error: err => console.error(err)
      });
    }
  }

  deleteProduit(id: number): void {
    if (confirm('Voulez-vous vraiment supprimer ce produit ?')) {
      this.produitService.deleteProduit(id).subscribe({
        next: () => this.loadProduits(),
        error: err => console.error(err)
      });
    }
  }
  get filteredProduit() {
    if (!this.searchText) return this.produits;
    return this.produits.filter(f =>
      f.nomP.toLowerCase().includes(this.searchText.toLowerCase())

    );
  }
}
