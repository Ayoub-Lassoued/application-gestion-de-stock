package com.ayoub.RFHUILLE.entites;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.io.Serializable;

@Entity
public class User implements Serializable {

   
	private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    @Column(nullable = false, unique = true)
    private String adress;
    @Column(nullable = false)
    private String motpass;
    private String role;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Mouvment> mouvements = new ArrayList<>();


    public User() { }

    public User(String nom, String adress, String motpass, String role) {
        this.nom = nom;
        this.adress = adress;
        this.motpass = motpass;
        this.role = role;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getAdress() { return adress; }
    public void setAdress(String adress) { this.adress = adress; }

    public String getMotpass() { return motpass; }
    public void setMotpass(String motpass) { this.motpass = motpass; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public List<Mouvment> getMouvements() { return mouvements; }
    public void setMouvements(List<Mouvment> mouvements) { this.mouvements = mouvements; }

    @Override
    public String toString() {
        return "User [id=" + id + ", nom=" + nom + ", adress=" + adress + ", role=" + role + "]";
    }
}
