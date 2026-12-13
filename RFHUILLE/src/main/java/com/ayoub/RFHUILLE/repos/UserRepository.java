package com.ayoub.RFHUILLE.repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ayoub.RFHUILLE.entites.User;

public interface UserRepository extends JpaRepository<User, Long> {
	 Optional<User> findByAdressAndMotpass(String adress, String motpass);


}
