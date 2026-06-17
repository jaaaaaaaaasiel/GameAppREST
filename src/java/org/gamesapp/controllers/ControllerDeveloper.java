package org.gamesapp.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.gamesapp.connection.MySQLConnection;
import org.gamesapp.models.Developer;

public class ControllerDeveloper {

    public Developer save(Developer d) throws SQLException {
        String sql = "INSERT INTO developer (name, country, foundationYear) VALUES(?, ?, ?);";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        
        pstm.setString(1, d.getName());
        pstm.setString(2, d.getCountry());
        pstm.setInt(3, d.getFoundationYear());
        
        pstm.executeUpdate();
        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            d.setIdDeveloper(rs.getInt(1));
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return d;
    }

    public List<Developer> getAll() throws SQLException {
        String sql = "SELECT * FROM developer;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();
        
        List<Developer> list = new ArrayList<>();
        while (rs.next()) {
            Developer d = new Developer();
            d.setIdDeveloper(rs.getInt("idDeveloper"));
            d.setName(rs.getString("name"));
            d.setCountry(rs.getString("country"));
            d.setFoundationYear(rs.getInt("foundationYear"));
            list.add(d);
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return list;
    }

    public boolean update(Developer d) throws SQLException {
        String sql = "UPDATE developer SET name = ?, country = ?, foundationYear = ? WHERE idDeveloper = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setString(1, d.getName());
        pstm.setString(2, d.getCountry());
        pstm.setInt(3, d.getFoundationYear());
        pstm.setInt(4, d.getIdDeveloper());
        
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM developer WHERE idDeveloper = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, id);
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }
}
