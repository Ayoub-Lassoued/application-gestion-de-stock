package com.ayoub.RFHUILLE.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ayoub.RFHUILLE.entites.Mouvment;
import com.ayoub.RFHUILLE.entites.MouvmentDTO;
import com.ayoub.RFHUILLE.entites.Produit;
import com.ayoub.RFHUILLE.entites.Stock;
import com.ayoub.RFHUILLE.entites.User;
import com.ayoub.RFHUILLE.repos.MouvmentRepository;
import com.ayoub.RFHUILLE.repos.ProduitRepository;
import com.ayoub.RFHUILLE.repos.UserRepository;

@Service
@Transactional
public class MouvmentService {

    private final MouvmentRepository mouvmentRepo;
    private final ProduitRepository produitRepo;
    private final UserRepository userRepo;
    private final StockService stockService;

    public MouvmentService(MouvmentRepository mouvmentRepo,
                           ProduitRepository produitRepo,
                           UserRepository userRepo,
                           StockService stockService) {
        this.mouvmentRepo = mouvmentRepo;
        this.produitRepo = produitRepo;
        this.userRepo = userRepo;
        this.stockService = stockService;
    }

    public Mouvment createMouvement(MouvmentDTO dto) {

        Produit produit = produitRepo.findById(dto.getIdP())
                .orElseThrow(() -> new RuntimeException("Produit introuvable"));

        Stock stock = produit.getStock();
        if (stock == null) throw new RuntimeException("Créer le stock avant le mouvement");

        int qte = dto.getQuantiteM();

        if ("ENTREE".equalsIgnoreCase(dto.getTypeM())) {
            stock.setQuantiteS(stock.getQuantiteS() + qte);
        } else if ("SORTIE".equalsIgnoreCase(dto.getTypeM())) {
            if (stock.getQuantiteS() < qte) throw new RuntimeException("Stock insuffisant");
            stock.setQuantiteS(stock.getQuantiteS() - qte);
        } else {
            throw new RuntimeException("Type de mouvement invalide");
        }

        stockService.updateStockQuantity(stock, stock.getQuantiteS());

        Mouvment mvt = new Mouvment();
        mvt.setProduit(produit);
        mvt.setTypeM(dto.getTypeM());
        mvt.setQuantiteM(qte);
        mvt.setDateM(LocalDateTime.now());

        User user = userRepo.findById(dto.getIdU())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));
        mvt.setUser(user);

        return mouvmentRepo.save(mvt);
    }

    
    public List<MouvmentDTO> getAllMouvments() {
        return mouvmentRepo.findAll().stream()
            .map(m -> {
                MouvmentDTO dto = new MouvmentDTO();
                dto.setIdM(m.getIdM());                 
                dto.setIdP(m.getProduit().getIdP());
                dto.setProduitNom(m.getProduit().getNomP());
                dto.setIdU(m.getUser().getId());
                dto.setUserNom(m.getUser().getNom());
                dto.setTypeM(m.getTypeM());
                dto.setQuantiteM(m.getQuantiteM());
                dto.setDateM(m.getDateM());             
                return dto;
            })
            .collect(Collectors.toList());
    }


    public MouvmentDTO getMouvmentById(Long id) {
        Mouvment m = mouvmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Mouvement introuvable"));

        MouvmentDTO dto = new MouvmentDTO();
        dto.setIdM(m.getIdM());                    
        dto.setIdP(m.getProduit().getIdP());
        dto.setProduitNom(m.getProduit().getNomP());
        dto.setIdU(m.getUser().getId());
        dto.setUserNom(m.getUser().getNom());
        dto.setTypeM(m.getTypeM());
        dto.setQuantiteM(m.getQuantiteM());
        dto.setDateM(m.getDateM());                

        return dto;
    }
}

