package com.ayoub.RFHUILLE.entites;

import java.time.LocalDate;
import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Commande implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idC;

    private int quantiteC;
    private LocalDate dateCommande;
    private LocalDate dateReception;
   

    @ManyToOne
    @JoinColumn(name = "idP")
    private Produit produit;

    @ManyToOne
    @JoinColumn(name = "idF")
    private Fournisseur fournisseur;

    public Commande() { }

    public Commande(int quantiteC, LocalDate dateCommande, LocalDate dateReception) {
        this.quantiteC = quantiteC;
        this.dateCommande = dateCommande;
        this.dateReception = dateReception;
     
    }

    // Getters & Setters
    public Long getIdC() { return idC; }
    public void setIdC(Long idC) { this.idC = idC; }

    public int getQuantiteC() { return quantiteC; }
    public void setQuantiteC(int quantiteC) { this.quantiteC = quantiteC; }

    public LocalDate getDateCommande() { return dateCommande; }
    public void setDateCommande(LocalDate dateCommande) { this.dateCommande = dateCommande; }

    public LocalDate getDateReception() { return dateReception; }
    public void setDateReception(LocalDate dateReception) { this.dateReception = dateReception; }

    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }

    public Fournisseur getFournisseur() { return fournisseur; }
    public void setFournisseur(Fournisseur fournisseur) { this.fournisseur = fournisseur; }}

   
