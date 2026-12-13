package com.ayoub.RFHUILLE.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ayoub.RFHUILLE.entites.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {



}
