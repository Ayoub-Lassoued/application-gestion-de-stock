package com.ayoub.RFHUILLE.entites;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;

@Entity
public class Stock implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idS;

    private Integer quantiteS;
    private String status;

    @OneToOne
    @JsonIgnore 
    @JoinColumn(name = "produit_id") 
    private Produit produit;


   
    public Stock() { }

    public Stock(Integer quantiteS, String status) {
        this.quantiteS = quantiteS;
        this.status = status;
    }

  
    public Long getIdS() {
        return idS;
    }

    public void setIdS(Long idS) {
        this.idS = idS;
    }

    public Integer getQuantiteS() {
        return quantiteS;
    }

    public void setQuantiteS(Integer quantiteS) {
        this.quantiteS = quantiteS;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Produit getProduit() {
        return produit;
    }

    public void setProduit(Produit produit) {
        this.produit = produit;
    }

    @Override
    public String toString() {
        return "Stock [idS=" + idS + ", quantiteS=" + quantiteS + ", status=" + status + "]";
    }
}
