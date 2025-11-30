package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    // Mapping for Admin page
    @GetMapping("/admin-role")
    public String adminPage() {
        return "admin/panel";  // Return the admin.html view
    }

    // Mapping for Care Provider page
    @GetMapping("/care-provider")
    public String careProviderPage() {
        return "carehomes";  // Return the care-provider.html view
    }

    // Mapping for Social Service page
    @GetMapping("/social-service")
    public String socialServicePage() {
        return "carehomes";  // Return the social-service.html view
    }
}
