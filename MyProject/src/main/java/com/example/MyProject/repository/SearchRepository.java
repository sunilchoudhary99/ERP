package com.example.MyProject.repository;


import com.example.MyProject.Model.SearchResult;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SearchRepository extends JpaRepository<SearchResult, Long> {
    List<SearchResult> findByTitleContainingIgnoreCase(String keyword);
}
