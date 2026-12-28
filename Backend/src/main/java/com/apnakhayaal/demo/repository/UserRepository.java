
package com.apnakhayaal.demo.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import java.util.Map;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int getUserCount() {

        String sql = "SELECT COUNT(*) FROM users";

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class
        );

        return count != null ? count : 0;
    }

    public int registerUser(
            String fullName,
            Integer age,
            String email,
            String mobile,
            String password,
            String role,
            String preferredLanguage
    ) {

        String sql = "INSERT INTO users " +
                "(full_name, age, email, mobile, password, role, preferred_language) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        return jdbcTemplate.update(
                sql,
                fullName,
                age,
                email,
                mobile,
                password,
                role,
                preferredLanguage
        );
    }
    public Map<String, Object> getUserByEmail(String email) {

        String sql = "SELECT user_id, full_name, email, password, role " +
                "FROM users WHERE email = ?";

        try {
            return jdbcTemplate.queryForMap(sql, email);
        } catch (org.springframework.dao.EmptyResultDataAccessException e) {
            return null;
        }
    }
}
