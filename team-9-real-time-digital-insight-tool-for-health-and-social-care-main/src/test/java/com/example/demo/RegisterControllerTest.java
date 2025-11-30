package com.example.demo;


import com.example.demo.register.Register;
import com.example.demo.register.RegisterController;
import com.example.demo.register.RegisterRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;

import static org.mockito.Mockito.*;

class RegisterControllerTest {

    private RegisterController registerController;
    private RegisterRepository mockRepository;
    private Model mockModel;
    private BindingResult mockBindingResult;

    @BeforeEach
    void setUp() {
        mockRepository = mock(RegisterRepository.class);
        mockModel = mock(Model.class);
        mockBindingResult = mock(BindingResult.class);
        registerController = new RegisterController(mockRepository);
    }

    @Test
    void testInvalidPassword() {
        //Register with various invalid passwords
        Register register = new Register();
        register.setUserEmail("valid.email@example.com"); // Valid email

        when(mockBindingResult.hasErrors()).thenReturn(false);
        when(mockRepository.emailExists(register.getUserEmail())).thenReturn(false);

        register.setUserPassword("Password1"); // Missing special character
        registerController.registerUser(register, mockBindingResult, mockModel);
        verify(mockBindingResult).rejectValue("userPassword", "error.userPassword", "Password must include uppercase, lowercase, number, and special character");

        reset(mockBindingResult); // Reset mock to clear previous interactions
        register.setUserPassword("Password!"); // Missing number
        registerController.registerUser(register, mockBindingResult, mockModel);
        verify(mockBindingResult).rejectValue("userPassword", "error.userPassword", "Password must include uppercase, lowercase, number, and special character");


        reset(mockBindingResult);
        register.setUserPassword("password1!"); // Missing uppercase
        registerController.registerUser(register, mockBindingResult, mockModel);
        verify(mockBindingResult).rejectValue("userPassword", "error.userPassword", "Password must include uppercase, lowercase, number, and special character");


        reset(mockBindingResult);
        register.setUserPassword("PASSWORD1!"); // Missing lowercase
        registerController.registerUser(register, mockBindingResult, mockModel);
        verify(mockBindingResult).rejectValue("userPassword", "error.userPassword", "Password must include uppercase, lowercase, number, and special character");
    }
}