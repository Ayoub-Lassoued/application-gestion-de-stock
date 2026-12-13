package com.ayoub.RFHUILLE.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ayoub.RFHUILLE.entites.Stock;
import com.ayoub.RFHUILLE.services.StockService;

@RestController
@RequestMapping("/stocks")
@CrossOrigin(origins = "http://localhost:4200")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

   
    @PostMapping("/produit/{produitId}")
    public ResponseEntity<Stock> createStockWithProduit(
            @PathVariable Long produitId,
            @RequestBody Stock stock) {

        if (stock.getQuantiteS() == null || stock.getQuantiteS() < 0) {
            return ResponseEntity.badRequest().build();
        }

        Stock created = stockService.createStockWithProduit(stock, produitId);
        return new ResponseEntity<>(created, HttpStatus.CREATED);
    }

    
    @GetMapping("/produit/{produitId}")
    public ResponseEntity<Stock> getStock(@PathVariable Long produitId) {
        return stockService.getStockByProduitId(produitId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

   
    @GetMapping
    public List<Stock> getAllStocks() {
        return stockService.getAllStocks();
    }

   
    @PutMapping("/{produitId}")
    public ResponseEntity<Stock> updateStockQuantity(
            @PathVariable Long produitId,
            @RequestParam int quantite) {

        Stock stock = stockService.getStockByProduitId(produitId)
                .orElseThrow(() -> new RuntimeException("Stock non trouvé"));

        stockService.updateStockQuantity(stock, quantite);
        return ResponseEntity.ok(stock);
    }
    @PatchMapping("/produit/{produitId}/add")
    public ResponseEntity<Stock> addStockToProduit(
            @PathVariable Long produitId,
            @RequestParam int quantite) {

        if (quantite <= 0) {
            return ResponseEntity.badRequest().build(); 
        }

      
        Stock stock = stockService.getStockByProduitId(produitId)
                .orElseGet(() -> stockService.createStockWithProduit(new Stock(quantite, null), produitId));

        if (stock.getQuantiteS() != quantite) {
            stockService.updateStockQuantity(stock, stock.getQuantiteS() + quantite);
        }

        return ResponseEntity.ok(stock);
    }

    }
