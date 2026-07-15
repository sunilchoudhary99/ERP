package com.example.MyProject.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import com.example.MyProject.Model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
