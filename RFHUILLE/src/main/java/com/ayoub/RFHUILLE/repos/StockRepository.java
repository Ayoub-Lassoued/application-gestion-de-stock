package com.ayoub.RFHUILLE.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import com.ayoub.RFHUILLE.entites.Stock;

public interface StockRepository extends JpaRepository<Stock,Long> {
	 Optional<Stock> findByProduitIdP(Long idP);

}
