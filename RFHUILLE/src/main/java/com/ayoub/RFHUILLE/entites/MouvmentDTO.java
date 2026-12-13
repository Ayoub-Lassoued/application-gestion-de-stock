package com.ayoub.RFHUILLE.entites;

import java.time.LocalDateTime;

public class MouvmentDTO {
    private Long idM;          
    private Long idP;
    private Long idU;
    private String typeM;
    private int quantiteM;
    private LocalDateTime dateM; 

  
    private String produitNom;
    private String userNom;

   
    public Long getIdM() { return idM; }
    public void setIdM(Long idM) { this.idM = idM; }

    public Long getIdP() { return idP; }
    public void setIdP(Long idP) { this.idP = idP; }

    public Long getIdU() { return idU; }
    public void setIdU(Long idU) { this.idU = idU; }

    public String getTypeM() { return typeM; }
    public void setTypeM(String typeM) { this.typeM = typeM; }

    public int getQuantiteM() { return quantiteM; }
    public void setQuantiteM(int quantiteM) { this.quantiteM = quantiteM; }

    public LocalDateTime getDateM() { return dateM; }
    public void setDateM(LocalDateTime dateM) { this.dateM = dateM; }

    public String getProduitNom() { return produitNom; }
    public void setProduitNom(String produitNom) { this.produitNom = produitNom; }

    public String getUserNom() { return userNom; }
    public void setUserNom(String userNom) { this.userNom = userNom; }
}
