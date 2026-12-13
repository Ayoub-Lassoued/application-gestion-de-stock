package com.ayoub.RFHUILLE.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ayoub.RFHUILLE.entites.Fournisseur;
import com.ayoub.RFHUILLE.repos.FournisseurRepository;


@Service
public class FournisseurService {

    private final FournisseurRepository fournisseurRepo;

    public FournisseurService(FournisseurRepository fournisseurRepo) {
        this.fournisseurRepo = fournisseurRepo;
    }

    public Fournisseur createFournisseur(Fournisseur f) {
        return fournisseurRepo.save(f);
    }

    public List<Fournisseur> getAllFournisseurs() {
        return fournisseurRepo.findAll();
    }

    public Optional<Fournisseur> getFournisseurById(Long id) {
        return fournisseurRepo.findById(id);
    }

    public Fournisseur updateFournisseur(Long id, Fournisseur newF) {

        Fournisseur f = fournisseurRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Fournisseur not found"));

        f.setNomF(newF.getNomF());
        f.setAdresseF(newF.getAdresseF());

        return fournisseurRepo.save(f);
    }


    public void deleteFournisseur(Long id) {
        fournisseurRepo.deleteById(id);
    }
}
