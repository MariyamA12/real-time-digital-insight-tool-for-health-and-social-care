package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class index {

    // Mapping for the home page
    @GetMapping("/")
    public String home() {
        return "index"; // Maps to index.html in src/main/resources/templates
    }

    // Mapping for the admin page
    @GetMapping("/admin")
    public String admin() {
        return "admin"; // Maps to admin.html in src/main/resources/templates
    }
}
