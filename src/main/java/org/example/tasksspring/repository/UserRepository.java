package org.example.tasksspring.repository;

import org.example.tasksspring.databaseConnection.databaseConnection;
import org.example.tasksspring.model.User;
import org.example.tasksspring.service.userService;
import org.springframework.stereotype.Repository;

import java.sql.*;

@Repository
public class userRepository {
    private userService userService;
    public userRepository(userService userService) {
        this.userService = userService;
    }

    public void getAllUsers() {
        String sql =  "select * from users";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            while(rs.next()) {
                String username = rs.getString("username");
            }
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public User addUser(User user) {
        String sql = "INSERT INTO users (id, username, tasks) VALUES (?, ?, ?)";

        try (Connection conn = databaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, user.getId());
            pstmt.setString(2, user.getUserName());
            pstmt.setString(3, user.getTasks() != null ? user.getTasks().toString() : null);

            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return user;
    }

    
}
