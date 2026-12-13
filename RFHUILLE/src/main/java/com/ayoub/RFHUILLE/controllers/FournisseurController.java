package com.ayoub.RFHUILLE.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.*;
import com.ayoub.RFHUILLE.entites.Fournisseur;
import com.ayoub.RFHUILLE.services.FournisseurService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/fournisseurs")
public class FournisseurController {

    private final FournisseurService fournisseurService;

    public FournisseurController(FournisseurService fournisseurService) {
        this.fournisseurService = fournisseurService;
    }

    @PostMapping
    public Fournisseur createFournisseur(@RequestBody Fournisseur fournisseur) {
        return fournisseurService.createFournisseur(fournisseur);
    }

    @GetMapping("/{id}")
    public Optional<Fournisseur> getFournisseur(@PathVariable Long id) {
        return fournisseurService.getFournisseurById(id);
    }

    @GetMapping
    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurService.getAllFournisseurs();
    }

    @PutMapping("/{id}")
    public Fournisseur updateFournisseur(
            @PathVariable Long id,
            @RequestBody Fournisseur fournisseur) {

        return fournisseurService.updateFournisseur(id, fournisseur);
    }

    @DeleteMapping("/{id}")
    public void deleteFournisseur(@PathVariable Long id) {
        fournisseurService.deleteFournisseur(id);
    }
}
