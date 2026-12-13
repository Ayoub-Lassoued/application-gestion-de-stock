package com.ayoub.RFHUILLE.entites;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Produit implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idP;

    private String nomP;
    private String desP; 
    private Double prixP;
    private Integer seuilMin;
    private String imageP;

    @OneToMany(mappedBy = "produit")
    @JsonIgnore 
    private List<Mouvment> mouvements = new ArrayList<>();

    @OneToOne(mappedBy = "produit", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Stock stock;

  

    @OneToMany(mappedBy = "produit")
    @JsonIgnore
    private List<Commande> commandes = new ArrayList<>();

    public Produit() { }

    public Produit(String nomP, String desP, double prixP, int seuilMin, String imageP) {
        this.nomP = nomP;
        this.desP = desP;
        this.prixP = prixP;
        this.seuilMin = seuilMin;
        this.imageP = imageP;
    }

  
    public Long getIdP() { return idP; }
    public void setIdP(Long idP) { this.idP = idP; }

    public String getNomP() { return nomP; }
    public void setNomP(String nomP) { this.nomP = nomP; }

    public String getDesP() { return desP; }
    public void setDesP(String desP) { this.desP = desP; }

    public double getPrixP() { return prixP; }
    public void setPrixP(double prixP) { this.prixP = prixP; }

    public int getSeuilMin() { return seuilMin; }
    public void setSeuilMin(int seuilMin) { this.seuilMin = seuilMin; }

    public String getImageP() { return imageP; }
    public void setImageP(String imageP) { this.imageP = imageP; }

    public List<Mouvment> getMouvements() { return mouvements; }
    public void setMouvements(List<Mouvment> mouvements) { this.mouvements = mouvements; }

    public Stock getStock() { return stock; }
    public void setStock(Stock stock) { this.stock = stock; }



    public List<Commande> getCommandes() { return commandes; }
    public void setCommandes(List<Commande> commandes) { this.commandes = commandes; }

    @Override
    public String toString() {
        return "Produit [idP=" + idP + ", nomP=" + nomP + ", desP=" + desP + ", prixP=" + prixP
                + ", seuilMin=" + seuilMin + ", imageP=" + imageP + "]";
    }
}
