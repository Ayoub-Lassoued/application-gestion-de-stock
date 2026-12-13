import { Component } from '@angular/core';
import { Commande } from '../model/commande.model';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { CommandeService } from '../services/CommandeService';
import { CommandeDTO } from '../model/commandeDTO.model';
import { Produit } from '../model/produit.model';
import { Fornisseur } from '../model/fornisseur.model';
import jsPDF from 'jspdf';

@Component({
  selector: 'app-commande-mangment',
  templateUrl: './commande-mangment.component.html',
  styleUrls: ['./commande-mangment.component.css']
})
export class CommandeMangmentComponent {

  commandes: Commande[] = [];
  produits: Produit[] = [];
  fournisseurs: Fornisseur[] = [];
  produitSelected: Produit & { quantite?: number } | null = null;

  commandeForm: FormGroup;
  editingId: number | null = null;

  constructor(private service: CommandeService, private fb: FormBuilder) {
    this.commandeForm = this.fb.group({
      idP: ['', Validators.required],
      idF: ['', Validators.required],
      quantiteC: ['', Validators.required],
      dateCommande: ['', Validators.required],
      dateReception: ['', Validators.required]
    });
  }

  ngOnInit(): void {
    this.loadCommandes();
    this.loadReferentiels();
  }

  // ------------------ Charger les commandes et référentiels ------------------
  loadCommandes() {
    this.service.getAllCommandes().subscribe(data => this.commandes = data);
  }

  loadReferentiels() {
    this.service.getProduits().subscribe(p => this.produits = p);
    this.service.getFournisseurs().subscribe(f => this.fournisseurs = f);
  }

  // ------------------ Sélection du produit ------------------
  onProduitChange(idP: number | null) {
    const id = idP ? +idP : null; // convert string to number
    if (!id) {
      this.produitSelected = null;
      return;
    }

    this.service.getStockByProduit(id).subscribe(
      stock => {
        const produit = this.produits.find(p => p.idP == id);
        if (produit) {
          this.produitSelected = { ...produit, quantite: stock.quantiteS };
        }
      },
      error => {
        this.produitSelected = null;
        alert('Stock non trouvé pour ce produit !');
      }
    );
  }


  // ------------------ Créer ou modifier ------------------
  submit() {
    const dto: CommandeDTO = this.commandeForm.value;

    // Vérifier stock côté front (optionnel)
    if (this.produitSelected && dto.quantiteC > this.produitSelected.quantite!) {
      alert(`Stock insuffisant ! Disponible : ${this.produitSelected.quantite}`);
      return;
    }

    if (this.editingId) {
      this.service.updateCommande(this.editingId, dto).subscribe(() => {
        this.loadCommandes();
        this.resetForm();
      });
    } else {
      this.service.createCommande(dto).subscribe(() => {
        this.loadCommandes();
        this.resetForm();
      });
    }
  }

  // ------------------ Modifier une commande ------------------
  edit(c: Commande) {
    this.editingId = c.idC;
    this.commandeForm.patchValue({
      idP: c.produit?.idP,
      idF: c.fournisseur?.idF,
      quantiteC: c.quantiteC,
      dateCommande: c.dateCommande,
      dateReception: c.dateReception
    });
    this.onProduitChange(c.produit?.idP || 0);
  }

  // ------------------ Supprimer une commande ------------------
  delete(id: number) {
    this.service.deleteCommande(id).subscribe(() => this.loadCommandes());
  }

  resetForm() {
    this.editingId = null;
    this.produitSelected = null;
    this.commandeForm.reset();
  }

  // ------------------ Générer PDF ------------------
  generatePdf(c: Commande) {
    const doc = new jsPDF();

    doc.setFontSize(16);
    doc.text('FACTURE DE COMMANDE', 20, 20);

    doc.setFontSize(12);
    doc.text(`ID Commande: ${c.idC}`, 20, 40);
    doc.text(`Produit: ${c.produit?.nomP}`, 20, 50);
    doc.text(`Fournisseur: ${c.fournisseur?.nomF}`, 20, 60);
    doc.text(`Quantité: ${c.quantiteC}`, 20, 70);
    doc.text(`Date Commande: ${c.dateCommande}`, 20, 80);
    doc.text(`Date Réception: ${c.dateReception}`, 20, 90);

    doc.save(`facture_commande_${c.idC}.pdf`);
  }



}
