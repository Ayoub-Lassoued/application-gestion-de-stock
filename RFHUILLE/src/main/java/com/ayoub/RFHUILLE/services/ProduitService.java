package com.ayoub.RFHUILLE.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ayoub.RFHUILLE.entites.Produit;
import com.ayoub.RFHUILLE.entites.ProduitStockDTO;
import com.ayoub.RFHUILLE.repos.ProduitRepository;


@Service
public class ProduitService {

    private final ProduitRepository produitRepo;

    public ProduitService(ProduitRepository produitRepo) {
        this.produitRepo = produitRepo;
    }

    public Produit createProduit(Produit p) {
        return produitRepo.save(p);
    }

    public List<Produit> getAllProduits() {
        return produitRepo.findAll();
    }

    public Optional<Produit> getProduitById(Long id) {
        return produitRepo.findById(id);
    }

    public Produit updateProduit(Long id, Produit newProduit) {
        Produit existingProduit = produitRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Produit not found"));

        existingProduit.setNomP(newProduit.getNomP());
        existingProduit.setDesP(newProduit.getDesP());
        existingProduit.setPrixP(newProduit.getPrixP());
        existingProduit.setSeuilMin(newProduit.getSeuilMin());
        existingProduit.setImageP(newProduit.getImageP());
     

        return produitRepo.save(existingProduit);
    }

    public void deleteProduit(Long id) {
        produitRepo.deleteById(id);
    }

  
    public List<ProduitStockDTO> getProduitsStock() {
        return getAllProduits().stream().map(p -> {
            Integer quantite = p.getStock() != null ? p.getStock().getQuantiteS() : 0;
            String status = p.getStock() != null ? p.getStock().getStatus() : "N/A";
            return new ProduitStockDTO(
                p.getIdP(),
                p.getNomP(),
                p.getDesP(),
                p.getPrixP(),
                p.getSeuilMin(),
                p.getImageP(),
                quantite,
                status
            );
        }).toList();
    }
  



}
