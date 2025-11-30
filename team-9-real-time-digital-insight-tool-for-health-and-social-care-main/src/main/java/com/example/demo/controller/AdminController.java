package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    // Render the admin panel
    @GetMapping("/panel")
    public String adminPanel(Model model) {
        List<User> pendingUsers = userService.getUsersByStatus("Pending");
        System.out.println("Pending Users retrieved: " + pendingUsers.size()); // Debug log

        model.addAttribute("pendingUsers", pendingUsers);
        model.addAttribute("pendingCount", pendingUsers.size()); //Pass the size
        model.addAttribute("approvedUsers", userService.getUsersByStatus("Approved"));
        model.addAttribute("deniedUsers", userService.getUsersByStatus("Denied"));
        return "admin";
    }

    // Approve a user
    @PostMapping("/approve")
    public String approveUser(@RequestParam Integer id) {
        userService.updateUserStatusAndAddToUsers(id, "Approved");
        return "redirect:/admin/panel";
    }

    // Deny a user
    @PostMapping("/deny")
    public String denyUser(@RequestParam Integer id) {
        userService.updateUserStatusAndAddToUsers(id, "Denied");
        return "redirect:/admin/panel";
    }

    // Approve a denied user and move them to the approved list
    @PostMapping("/approveDenied")
    public String approveDeniedUser(@RequestParam Integer id) {
        userService.updateUserStatusAndAddToUsers(id, "Approved");
        return "redirect:/admin/panel";
    }

    // Delete a denied user from the database
    @PostMapping("/deleteUser") // changed the endpoint to match tasks
    public String deleteUser(@RequestParam Integer id) {
        System.out.println("Received ID: " + id); //debug
        userService.deleteUserById(id);
        return "redirect:/admin/panel";
    }

    /*@PostMapping("/deleteDenied")
    public String deleteDeniedUser(@RequestParam Integer id) {
        try {
            userService.deleteUserById(id);
            return "redirect:/admin/panel";
        } catch (Exception e) {
            e.printStackTrace();
            // Handle the error gracefully
            return "redirect:/admin/panel?error=true"; // Optional redirect with an error message
        }
    }*/
}
