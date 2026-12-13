package com.ayoub.RFHUILLE.controllers;

import java.util.List;
import java.util.Optional;
import org.springframework.web.bind.annotation.*;
import com.ayoub.RFHUILLE.entites.Commande;
import com.ayoub.RFHUILLE.entites.CommandeDTO;
import com.ayoub.RFHUILLE.services.CommandeService;



@RestController
@RequestMapping("/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

   
    @PostMapping
    public Commande createCommande(@RequestBody CommandeDTO dto) {
        return commandeService.createCommande(dto);
    }

  
    @GetMapping
    public List<Commande> getAllCommandes() {
        return commandeService.getAllCommandes();
    }

   
    @GetMapping("/{id}")
    public Optional<Commande> getCommande(@PathVariable Long id) {
        return commandeService.getCommandeById(id);
    }

   
    @PutMapping("/{id}")
    public Commande updateCommande(@PathVariable Long id, @RequestBody CommandeDTO dto) {
        return commandeService.updateCommande(id, dto);
    }

    @DeleteMapping("/{id}")
    public void deleteCommande(@PathVariable Long id) {
        commandeService.deleteCommande(id);
    }
    
}
