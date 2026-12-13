package com.ayoub.RFHUILLE.entites;



public class CommandeDTO {
    private int quantiteC;
    private String dateCommande;
    private String dateReception;
    private String status;
    private Long idP; 
    private Long idF; 

    public CommandeDTO() {}

   
    public int getQuantiteC() { return quantiteC; }
    public void setQuantiteC(int quantiteC) { this.quantiteC = quantiteC; }

    public String getDateCommande() { return dateCommande; }
    public void setDateCommande(String dateCommande) { this.dateCommande = dateCommande; }

    public String getDateReception() { return dateReception; }
    public void setDateReception(String dateReception) { this.dateReception = dateReception; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Long getIdP() { return idP; }
    public void setIdP(Long idP) { this.idP = idP; }

    public Long getIdF() { return idF; }
    public void setIdF(Long idF) { this.idF = idF; }
}

