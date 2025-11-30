package com.example.demo.register;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class RegisterRepository {

    private final JdbcTemplate jdbcTemplate;

    public RegisterRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    //Save data submitted through form to the database
    public void save(String userType, String userEmail, String userPassword) {

        int roleId = getRoleIdForUserType(userType);

        String sql = """ 
                INSERT INTO user_approvals (username, password, status, roleid) 
                VALUES (?, ?, 'Pending', ?)
                """;
        jdbcTemplate.update(sql, userEmail, userPassword, roleId);
    }

    // Get the roleID based on the userType
    private int getRoleIdForUserType(String userType) {
        String sql = "SELECT RoleID FROM roles WHERE Name = ?";
        Integer roleId = jdbcTemplate.queryForObject(sql, Integer.class, userType);
        if (roleId == null) {
            throw new IllegalArgumentException("Invalid user type: " + userType);
        }
        return roleId;
    }

    // Check if email already exists in the database
    public boolean emailExists(String userEmail) {
        String sql = "SELECT COUNT(*) FROM user_approvals WHERE username = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, userEmail);
        return count != null && count > 0;
    }
}
