package com.ayoub.RFHUILLE.services;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ayoub.RFHUILLE.entites.Commande;
import com.ayoub.RFHUILLE.entites.CommandeDTO;
import com.ayoub.RFHUILLE.entites.Produit;
import com.ayoub.RFHUILLE.entites.Fournisseur;
import com.ayoub.RFHUILLE.entites.Stock;
import com.ayoub.RFHUILLE.repos.CommandeRepository;
import com.ayoub.RFHUILLE.repos.ProduitRepository;
import com.ayoub.RFHUILLE.repos.FournisseurRepository;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepo;
    private final ProduitRepository produitRepo;
    private final FournisseurRepository fournisseurRepo;
    private final StockService stockService; 

    public CommandeService(CommandeRepository commandeRepo,
                           ProduitRepository produitRepo,
                           FournisseurRepository fournisseurRepo,
                           StockService stockService) {
        this.commandeRepo = commandeRepo;
        this.produitRepo = produitRepo;
        this.fournisseurRepo = fournisseurRepo;
        this.stockService = stockService;
    }

   
    @Transactional
    public Commande createCommande(CommandeDTO dto) {
        Produit produit = produitRepo.findById(dto.getIdP())
                .orElseThrow(() -> new RuntimeException("Produit non trouve"));
        Fournisseur fournisseur = fournisseurRepo.findById(dto.getIdF())
                .orElseThrow(() -> new RuntimeException("Fournisseur non trouve"));

      
        Stock stock = stockService.getStockByProduitId(produit.getIdP())
                .orElseThrow(() -> new RuntimeException("Stock du produit  non trouve"));

       
        if (stock.getQuantiteS() < dto.getQuantiteC()) {
            throw new RuntimeException("Stock insuffisant! Disponible: " + stock.getQuantiteS());
        }

        
        stock.setQuantiteS(stock.getQuantiteS() - dto.getQuantiteC());
        stockService.updateStockQuantity(stock, stock.getQuantiteS());

        Commande c = new Commande();
        c.setQuantiteC(dto.getQuantiteC());
        c.setDateCommande(LocalDate.parse(dto.getDateCommande()));
        c.setDateReception(LocalDate.parse(dto.getDateReception()));
        c.setProduit(produit);
        c.setFournisseur(fournisseur);

        return commandeRepo.save(c);
    }

    public List<Commande> getAllCommandes() {
        return commandeRepo.findAll();
    }

 
    public Optional<Commande> getCommandeById(Long id) {
        return commandeRepo.findById(id);
    }

    @Transactional
    public Commande updateCommande(Long id, CommandeDTO dto) {
        Commande c = commandeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande  non trouve"));

        Produit produit = produitRepo.findById(dto.getIdP())
                .orElseThrow(() -> new RuntimeException("Produit  non trouve"));
        Fournisseur fournisseur = fournisseurRepo.findById(dto.getIdF())
                .orElseThrow(() -> new RuntimeException("Fournisseur  non trouve"));

        Stock stock = stockService.getStockByProduitId(produit.getIdP())
                .orElseThrow(() -> new RuntimeException("Stock du produit  non trouve"));

        int ancienQuantite = c.getQuantiteC();
        int nouvelleQuantite = dto.getQuantiteC();
        int diff = nouvelleQuantite - ancienQuantite;

        if (diff > 0 && stock.getQuantiteS() < diff) {
            throw new RuntimeException("Stock insuffisant pour la modification ! Disponible: " + stock.getQuantiteS());
        }

        stock.setQuantiteS(stock.getQuantiteS() - diff);
        stockService.updateStockQuantity(stock, stock.getQuantiteS());

        c.setQuantiteC(nouvelleQuantite);
        c.setDateCommande(LocalDate.parse(dto.getDateCommande()));
        c.setDateReception(LocalDate.parse(dto.getDateReception()));
        c.setProduit(produit);
        c.setFournisseur(fournisseur);

        return commandeRepo.save(c);
    }

    @Transactional
    public void deleteCommande(Long id) {
        Commande c = commandeRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande  non trouve"));

     
        Stock stock = stockService.getStockByProduitId(c.getProduit().getIdP())
                .orElseThrow(() -> new RuntimeException("Stock du produit  non trouve"));

        stock.setQuantiteS(stock.getQuantiteS() + c.getQuantiteC());
        stockService.updateStockQuantity(stock, stock.getQuantiteS());

        commandeRepo.deleteById(id);
    }
}
