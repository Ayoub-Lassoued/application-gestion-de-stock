package com.ayoub.RFHUILLE.entites;

public class ProduitStockDTO {
    private Long idP;
    private String nomP;
    private String desP;
    private Double prixP;
    private int seuilMin;
    private String imageP;
    private Integer quantiteS;
    private String status;

    public ProduitStockDTO(Long idP, String nomP, String desP, Double prixP,
                           int seuilMin, String imageP, Integer quantiteS, String status) {
        this.idP = idP;
        this.nomP = nomP;
        this.desP = desP;
        this.prixP = prixP;
        this.seuilMin = seuilMin;
        this.imageP = imageP;
        this.quantiteS = quantiteS;
        this.status = status;
    }

   
    public Long getIdP() { return idP; }
    public String getNomP() { return nomP; }
    public String getDesP() { return desP; }
    public Double getPrixP() { return prixP; }
    public int getSeuilMin() { return seuilMin; }
    public String getImageP() { return imageP; }
    public Integer getQuantiteS() { return quantiteS; }
    public String getStatus() { return status; }
}
