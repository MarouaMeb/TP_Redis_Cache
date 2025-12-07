package com.tp_archilog.tp_spring_cache_redis.service;


import com.tp_archilog.tp_spring_cache_redis.model.UserModel;
import com.tp_archilog.tp_spring_cache_redis.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Cacheable(value = "users")
    public List<UserModel> getAllUsers() {
        System.out.println(" ACCÈS BASE DE DONNÉES -- Lecture depuis MySQL " + new java.util.Date());

        return userRepository.findAll();
    }



    @CacheEvict(value = "users", allEntries = true)
    public void createUser(UserModel user) {

        System.out.println("CACHE VIDÉ -- Toutes les entrées supprimées");
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Cet email existe déjà !");
        }


        user.setPassword(passwordEncoder.encode(user.getPassword()));


        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }

        userRepository.save(user);
    }


    @CacheEvict(value = "users")
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
