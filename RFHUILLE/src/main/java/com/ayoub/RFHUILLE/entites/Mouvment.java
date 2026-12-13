package com.ayoub.RFHUILLE.entites;

import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import java.io.Serializable;

@Entity
public class Mouvment implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idM;

    private String typeM;
    private Integer quantiteM;
    private LocalDateTime dateM;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "produit_id")
    private Produit produit;

    public Mouvment() { }

    public Mouvment(String typeM, int quantiteM, LocalDateTime dateM) {
        this.typeM = typeM;
        this.quantiteM = quantiteM;
        this.dateM = dateM;
    }

    public Long getIdM() { return idM; }
    public void setIdM(Long idM) { this.idM = idM; }

    public String getTypeM() { return typeM; }
    public void setTypeM(String typeM) { this.typeM = typeM; }

    public int getQuantiteM() { return quantiteM; }
    public void setQuantiteM(int quantiteM) { this.quantiteM = quantiteM; }

    public LocalDateTime getDateM() { return dateM; }
    public void setDateM(LocalDateTime dateM) { this.dateM = dateM; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }

    @Override
    public String toString() {
        return "Mouvment [idM=" + idM + ", typeM=" + typeM + ", quantiteM=" + quantiteM
                + ", dateM=" + dateM + "]";
    }
}
