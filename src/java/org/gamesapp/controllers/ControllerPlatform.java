package org.gamesapp.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.gamesapp.connection.MySQLConnection;
import org.gamesapp.models.Platform;

public class ControllerPlatform {

    public Platform save(Platform p) throws SQLException {
        String sql = "INSERT INTO platform (name, company) VALUES(?, ?);";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        
        pstm.setString(1, p.getName());
        pstm.setString(2, p.getCompany());
        
        pstm.executeUpdate();
        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            p.setIdPlatform(rs.getInt(1));
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return p;
    }

    public List<Platform> getAll() throws SQLException {
        String sql = "SELECT * FROM platform;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();
        
        List<Platform> list = new ArrayList<>();
        while (rs.next()) {
            Platform p = new Platform();
            p.setIdPlatform(rs.getInt("idPlatform"));
            p.setName(rs.getString("name"));
            p.setCompany(rs.getString("company"));
            list.add(p);
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return list;
    }

    public boolean update(Platform p) throws SQLException {
        String sql = "UPDATE platform SET name = ?, company = ? WHERE idPlatform = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setString(1, p.getName());
        pstm.setString(2, p.getCompany());
        pstm.setInt(3, p.getIdPlatform());
        
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM platform WHERE idPlatform = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, id);
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }
}
