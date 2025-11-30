package com.example.demo.register;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    private final RegisterRepository registerRepository;

    public RegisterController(RegisterRepository registerRepository) {
        this.registerRepository = registerRepository;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("register", new Register());
        return "registerForm";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid Register register,
            BindingResult bindingResult,
            Model model) {


        // UserType validation
        String userType = register.getUserType();
        if (userType == null || userType.trim().isEmpty()) {
            bindingResult.rejectValue("userType", "error.userType", "User type is required");
        } else if (!(userType.equals("NHS Worker") || userType.equals("Care Provider") || userType.equals("Social Services"))) {
            bindingResult.rejectValue("userType", "error.userType", "Invalid user type selected");
        }

        // Email validation
        String userEmail = register.getUserEmail();
        if (userEmail == null || userEmail.trim().isEmpty()) {
            bindingResult.rejectValue("userEmail", "error.userEmail", "Email cannot be blank");
        } else if (!userEmail.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            bindingResult.rejectValue("userEmail", "error.userEmail", "Invalid email format");
        } else if (registerRepository.emailExists(userEmail)) {
            bindingResult.rejectValue("userEmail", "error.userEmail", "This email is already registered.");
        }

        // Password validation
        String userPassword = register.getUserPassword();
        if (userPassword == null || userPassword.trim().isEmpty()) {
            bindingResult.rejectValue("userPassword", "error.userPassword", "Password cannot be blank");
        } else if (userPassword.length() < 6 || userPassword.length() > 50) {
            bindingResult.rejectValue("userPassword", "error.userPassword", "Password must be between 6 and 50 characters");
        } else if (!userPassword.matches("^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{6,}$")) {
            bindingResult.rejectValue("userPassword", "error.userPassword", "Password must include uppercase, lowercase, number, and special character");
        }

        // Check for validation errors
        if (bindingResult.hasErrors()) {
            return "registerForm";
        }

        // Save user data
        registerRepository.save(
                register.getUserType(),
                register.getUserEmail(),
                register.getUserPassword()
        );

        model.addAttribute("successMessage", "Registration successful!");
        return "registerForm";
    }
}
