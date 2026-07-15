package com.example.MyProject.repository;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.MyProject.Model.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);
}
