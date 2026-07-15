package com.example.MyProject.controller;

import com.example.MyProject.repository.ContactRepository;
import com.example.MyProject.Model.Contact;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ContactRepository contactRepository;

    @GetMapping("/")
    public String home() {
        return "index";   // index.html
    }

    @GetMapping("/contact")
    public String contactForm(Model model) {
        model.addAttribute("contact", new Contact());
        return "contact";
    }

    @PostMapping("/contact")
    public String submitForm(@ModelAttribute Contact contact) {
        contactRepository.save(contact);
        return "redirect:/?success";
    }
}
