package com.example.MyProject.controller;



import com.example.MyProject.Model.SearchResult;
import com.example.MyProject.repository.SearchRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    private final SearchRepository searchRepository;

    public SearchController(SearchRepository searchRepository) {
        this.searchRepository = searchRepository;
    }

    @GetMapping
    public List<SearchResult> search(@RequestParam String q) {
        return searchRepository.findByTitleContainingIgnoreCase(q);
    }
}
