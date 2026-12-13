package com.ayoub.RFHUILLE.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ayoub.RFHUILLE.entites.Stock;
import com.ayoub.RFHUILLE.entites.Produit;
import com.ayoub.RFHUILLE.repos.StockRepository;
import com.ayoub.RFHUILLE.repos.ProduitRepository;

@Service
@Transactional
public class StockService {

    private final StockRepository stockRepository;
    private final ProduitRepository produitRepository;

    public StockService(StockRepository stockRepository, ProduitRepository produitRepository) {
        this.stockRepository = stockRepository;
        this.produitRepository = produitRepository;
    }

   
    public Stock createStockWithProduit(Stock stock, Long produitId) {
        Produit produit = produitRepository.findById(produitId)
            .orElseThrow(() -> new RuntimeException("Produit introuvable"));
        stock.setProduit(produit);


        if (stock.getQuantiteS() <= 0) stock.setStatus("RUPTURE");
        else if (stock.getQuantiteS() < produit.getSeuilMin()) stock.setStatus("ALERTE");
        else stock.setStatus("OK");

        return stockRepository.save(stock);
    }

  
    public void updateStockQuantity(Stock stock, int newQuantity) {
        stock.setQuantiteS(newQuantity);

        if (newQuantity <= 0) {
            stock.setStatus("RUPTURE");
            stock.setQuantiteS(0);
        } else if (newQuantity < stock.getProduit().getSeuilMin()) {
            stock.setStatus("ALERTE");
        } else {
            stock.setStatus("OK");
        }

        stockRepository.save(stock); 
    }


    public Optional<Stock> getStockByProduitId(Long produitId) {
        return stockRepository.findByProduitIdP(produitId);
    }


   
    public List<Stock> getAllStocks() {
        return stockRepository.findAll();
    }

  
    public void deleteStock(Long stockId) {
        stockRepository.deleteById(stockId);
    }
}
