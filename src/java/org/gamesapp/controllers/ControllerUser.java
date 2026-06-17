package org.gamesapp.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.gamesapp.connection.MySQLConnection;
import org.gamesapp.models.User;

public class ControllerUser {

    public User save(User u) throws SQLException {
        String sql = "INSERT INTO user (username, email, password, registrationDate, status) VALUES(?, ?, ?, ?, ?);";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        
        pstm.setString(1, u.getUsername());
        pstm.setString(2, u.getEmail());
        pstm.setString(3, u.getPassword());
        pstm.setString(4, u.getRegistrationDate());
        pstm.setInt(5, u.getStatus());
        
        pstm.executeUpdate();
        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            u.setIdUser(rs.getInt(1));
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return u;
    }

    public List<User> getAll() throws SQLException {
        String sql = "SELECT * FROM user WHERE status = 1;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();
        
        List<User> list = new ArrayList<>();
        while (rs.next()) {
            User u = new User();
            u.setIdUser(rs.getInt("idUser"));
            u.setUsername(rs.getString("username"));
            u.setEmail(rs.getString("email"));
            u.setPassword(rs.getString("password"));
            u.setRegistrationDate(rs.getString("registrationDate"));
            u.setStatus(rs.getInt("status"));
            list.add(u);
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return list;
    }

    public boolean update(User u) throws SQLException {
        String sql = "UPDATE user SET username = ?, email = ?, password = ?, registrationDate = ?, status = ? WHERE idUser = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setString(1, u.getUsername());
        pstm.setString(2, u.getEmail());
        pstm.setString(3, u.getPassword());
        pstm.setString(4, u.getRegistrationDate());
        pstm.setInt(5, u.getStatus());
        pstm.setInt(6, u.getIdUser());
        
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "UPDATE user SET status = 0 WHERE idUser = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, id);
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }
}
