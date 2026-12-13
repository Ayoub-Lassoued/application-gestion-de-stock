package com.ayoub.RFHUILLE.entites;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Fournisseur implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idF;

    private String nomF;
    private String adresseF;
    private String emailf;
    private String telf;

   

    @OneToMany(mappedBy = "fournisseur")
    @JsonIgnore
    private List<Commande> commandes = new ArrayList<>();

    public Fournisseur() {}

    public Fournisseur(String nomF, String adresseF, String emailf, String telf) {
        this.nomF = nomF;
        this.adresseF = adresseF;
        this.emailf = emailf;
        this.telf = telf;
    }

   
    public Long getIdF() { return idF; }
    public void setIdF(Long idF) { this.idF = idF; }

    public String getNomF() { return nomF; }
    public void setNomF(String nomF) { this.nomF = nomF; }

    public String getAdresseF() { return adresseF; }
    public void setAdresseF(String adresseF) { this.adresseF = adresseF; }

    public String getEmailf() { return emailf; }
    public void setEmailf(String emailf) { this.emailf = emailf; }

    public String getTelf() { return telf; }
    public void setTelf(String telf) { this.telf = telf; }

   

    public List<Commande> getCommandes() { return commandes; }
    public void setCommandes(List<Commande> commandes) { this.commandes = commandes; }
}

