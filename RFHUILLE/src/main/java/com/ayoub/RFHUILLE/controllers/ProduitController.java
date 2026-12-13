package com.ayoub.RFHUILLE.controllers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.ayoub.RFHUILLE.entites.Produit;
import com.ayoub.RFHUILLE.entites.ProduitStockDTO;
import com.ayoub.RFHUILLE.services.ProduitService;

@RestController
@RequestMapping("/produits")
@CrossOrigin(origins = "http://localhost:4200") 
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }
 
    // 🔹 Create Produit
    @PostMapping
    public Produit createProduit(@RequestBody Produit produit) {
        return produitService.createProduit(produit);
    }

    // 🔹 Get Produit by ID
    @GetMapping("/{id}")
    public Optional<Produit> getProduit(@PathVariable Long id) {
        return produitService.getProduitById(id);
    }

    // 🔹 Get all Produits
    @GetMapping
    public List<Produit> getAllProduits() {
        return produitService.getAllProduits();
    }

    // 🔹 Update Produit
    @PutMapping("/{id}")
    public Produit updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
        return produitService.updateProduit(id, produit);
    }

    // 🔹 Delete Produit
    @DeleteMapping("/{id}")
    public void deleteProduit(@PathVariable Long id) {
        produitService.deleteProduit(id);
    }

    // 🔹 Upload Image
    @PostMapping("/upload")
    public Map<String, String> uploadImage(@RequestParam("file") MultipartFile file) throws IOException {
        // اسم الملف مع timestamp لتجنب التعارض
        String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename().replaceAll("\\s+", "_");

        // مجلد رفع الصور
        Path uploadPath = Paths.get(System.getProperty("user.dir"), "uploads");
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // حفظ الملف
        Files.copy(file.getInputStream(), uploadPath.resolve(filename), StandardCopyOption.REPLACE_EXISTING);

        // إعادة JSON
        Map<String, String> response = new HashMap<>();
        response.put("filename", filename);
        return response;
    }
    @GetMapping("/produits-stock")
    public List<ProduitStockDTO> getProduitsStock() {
        return produitService.getAllProduits().stream()
            .map(p -> {
                int quantite = p.getStock() != null ? p.getStock().getQuantiteS() : 0;
                String status;

                if (p.getStock() != null) {
                    if (p.getStock().getStatus() == null) {
                        int seuil = p.getSeuilMin();
                        int qte = p.getStock().getQuantiteS();
                        if (qte <= 0) status = "RUPTURE";
                        else if (qte < seuil) status = "ALERTE";
                        else status = "OK";

                        p.getStock().setStatus(status); // فقط إذا أردت persist لاحقًا
                    } else {
                        status = p.getStock().getStatus();
                    }
                } else {
                    status = "N/A";
                }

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
            }).collect(Collectors.toList());
    }




}
