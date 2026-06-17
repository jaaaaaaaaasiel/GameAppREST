package org.gamesapp.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.gamesapp.connection.MySQLConnection;
import org.gamesapp.models.Category;

public class ControllerCategory {

    public Category save(Category c) throws SQLException {
        String sql = "INSERT INTO category (name, description) VALUES(?, ?);";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        
        pstm.setString(1, c.getName());
        pstm.setString(2, c.getDescription());
        
        pstm.executeUpdate();
        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            c.setIdCategory(rs.getInt(1));
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return c;
    }

    public List<Category> getAll() throws SQLException {
        String sql = "SELECT * FROM category;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();
        
        List<Category> list = new ArrayList<>();
        while (rs.next()) {
            Category c = new Category();
            c.setIdCategory(rs.getInt("idCategory"));
            c.setName(rs.getString("name"));
            c.setDescription(rs.getString("description"));
            list.add(c);
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return list;
    }

    public boolean update(Category c) throws SQLException {
        String sql = "UPDATE category SET name = ?, description = ? WHERE idCategory = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setString(1, c.getName());
        pstm.setString(2, c.getDescription());
        pstm.setInt(3, c.getIdCategory());
        
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM category WHERE idCategory = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, id);
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }
}
