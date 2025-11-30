package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    //Find users by their status
    public List<User> findUsersByStatus(String status) {
        String query = """
        SELECT ua.id, ua.username, ua.password, ua.status, r.Name AS roleName
        FROM user_approvals ua
        JOIN roles r ON ua.roleID = r.RoleID
        WHERE ua.status = ?;
    """;

        return jdbcTemplate.query(query, new Object[]{status}, (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password")); // Fetch the password
            user.setStatus(rs.getString("status"));
            user.setRoleName(rs.getString("roleName"));
            return user;
        });
    }

    //Updates the status of a user in the user_approvals table
    public void updateUserStatus(Integer id, String status) {
        String query = "UPDATE user_approvals SET status = ? WHERE id = ?";
        jdbcTemplate.update(query, status, id);
    }

    //To add an approved users from the user_approvals table to the users table

    public void addApprovedUserToUsersTable(String username) {
        String checkQuery = "SELECT COUNT(*) FROM users WHERE Username = ?";
        Integer count = jdbcTemplate.queryForObject(checkQuery, Integer.class, username);

        if (count == 0) {
            String insertQuery = """
            INSERT INTO users (Username, Password)
            SELECT username, password
            FROM user_approvals
            WHERE username = ? AND status = 'Approved';
        """;
            try {
                jdbcTemplate.update(insertQuery, username);
            } catch (DataAccessException e) {
                System.err.println("Error inserting user into users table: " + e.getMessage());
                e.printStackTrace();
            }
        } else {
            System.out.println("User " + username + " already exists in the users table.");
        }
    }

    // Delete a user by ID
    public void deleteUserById(Integer id) {
        String deleteQuery = "DELETE FROM user_approvals WHERE id = ?";
        jdbcTemplate.update(deleteQuery, id);
    }
    public User findUserById(Integer id) {
        String query = """
        SELECT ua.id, ua.username, ua.password, ua.status, r.Name AS roleName
        FROM user_approvals ua
        JOIN roles r ON ua.roleID = r.RoleID
        WHERE ua.id = ?;
    """;

        return jdbcTemplate.queryForObject(query, new Object[]{id}, (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setUsername(rs.getString("username"));
            user.setPassword(rs.getString("password"));
            user.setStatus(rs.getString("status"));
            user.setRoleName(rs.getString("roleName"));
            return user;
        });
    }
}
