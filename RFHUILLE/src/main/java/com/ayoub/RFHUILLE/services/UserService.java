
package com.ayoub.RFHUILLE.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.ayoub.RFHUILLE.entites.User;
import com.ayoub.RFHUILLE.repos.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User createUser(User u) {
        return userRepo.save(u);
    }

 
    public User login(String adress, String motpass) {
        return userRepo
            .findByAdressAndMotpass(adress, motpass)
            .orElseThrow(() -> new RuntimeException("Adresse ou mot de passe incorrect"));
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepo.findById(id);
    }

    public User updateUser(Long id, User newUser) {
        User u = userRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("User not found"));

        u.setNom(newUser.getNom());
        u.setAdress(newUser.getAdress());
        u.setMotpass(newUser.getMotpass());
        u.setRole(newUser.getRole());

        return userRepo.save(u);
    }

    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
}

