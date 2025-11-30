package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Fetch users by status
    public List<User> getUsersByStatus(String status) {
        return userRepository.findUsersByStatus(status);
    }

    // Approve a user and add them to the `users` table
    public void updateUserStatusAndAddToUsers(Integer id, String status) {
        userRepository.updateUserStatus(id, status);
        if ("Approved".equalsIgnoreCase(status)) {
            // Retrieve the username and add to users table
            User user = userRepository.findUsersByStatus("Approved")
                    .stream()
                    .filter(u -> u.getId() == id)
                    .findFirst()
                    .orElse(null);
            if (user != null) {
                userRepository.addApprovedUserToUsersTable(user.getUsername());
            }
        }
    }

    public void deleteUserById(Integer id) {
        // Find the user to determine if they are in the approved list
        User user = userRepository.findUserById(id);
        /*if (user != null && "Approved".equalsIgnoreCase(user.getStatus())) {
            userRepository.deleteFromUsersTable(user.getUsername()); // Delete from `users` table
        }*/
        userRepository.deleteUserById(id); // Delete from `user_approvals` table
    }

}
