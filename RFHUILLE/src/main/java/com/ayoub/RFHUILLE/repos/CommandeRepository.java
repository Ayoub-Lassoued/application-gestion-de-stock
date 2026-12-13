package com.ayoub.RFHUILLE.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ayoub.RFHUILLE.entites.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Long> {

}
