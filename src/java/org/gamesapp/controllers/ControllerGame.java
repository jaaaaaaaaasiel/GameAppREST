package org.gamesapp.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.gamesapp.connection.MySQLConnection;
import org.gamesapp.models.Game;

public class ControllerGame {

    // 1. CREATE
    public Game save(Game g) throws SQLException {
        String sql = "INSERT INTO game (title, description, releaseDate, price, idCategory, idDeveloper, status) VALUES(?, ?, ?, ?, ?, ?, ?);";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        
        pstm.setString(1, g.getTitle());
        pstm.setString(2, g.getDescription());
        pstm.setString(3, g.getReleaseDate());
        pstm.setDouble(4, g.getPrice());
        pstm.setInt(5, g.getIdCategory());
        pstm.setInt(6, g.getIdDeveloper());
        pstm.setInt(7, g.getStatus());
        
        pstm.executeUpdate();
        ResultSet rs = pstm.getGeneratedKeys();
        
        if (rs.next()) {
            g.setIdGame(rs.getInt(1));
        }
        
        rs.close();
        pstm.close();
        conn.close();
        conDB.close();
        
        return g;
    }

    // 2. READ ALL
    public List<Game> getAll() throws SQLException {
        String sql = "SELECT * FROM game WHERE status = 1;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();
        
        List<Game> list = new ArrayList<>();
        
        while (rs.next()) {
            Game g = new Game();
            g.setIdGame(rs.getInt("idGame"));
            g.setTitle(rs.getString("title"));
            g.setDescription(rs.getString("description"));
            g.setReleaseDate(rs.getString("releaseDate"));
            g.setPrice(rs.getDouble("price"));
            g.setIdCategory(rs.getInt("idCategory"));
            g.setIdDeveloper(rs.getInt("idDeveloper"));
            g.setStatus(rs.getInt("status"));
            list.add(g);
        }
        
        rs.close();
        pstm.close();
        conn.close();
        conDB.close();
        
        return list;
    }

    // 3. READ BY ID
    public Game getById(int id) throws SQLException {
        String sql = "SELECT * FROM game WHERE idGame = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, id);
        ResultSet rs = pstm.executeQuery();
        
        Game g = null;
        if (rs.next()) {
            g = new Game();
            g.setIdGame(rs.getInt("idGame"));
            g.setTitle(rs.getString("title"));
            g.setDescription(rs.getString("description"));
            g.setReleaseDate(rs.getString("releaseDate"));
            g.setPrice(rs.getDouble("price"));
            g.setIdCategory(rs.getInt("idCategory"));
            g.setIdDeveloper(rs.getInt("idDeveloper"));
            g.setStatus(rs.getInt("status"));
        }
        
        rs.close();
        pstm.close();
        conn.close();
        conDB.close();
        
        return g;
    }
    
    // Buscar juegos por Categoría
    public List<Game> getByCategory(int idCategory) throws SQLException {
        String sql = "SELECT * FROM game WHERE idCategory = ? AND status = 1;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, idCategory);
        ResultSet rs = pstm.executeQuery();

        List<Game> list = new ArrayList<>();
        while (rs.next()) {
            Game g = new Game();
            g.setIdGame(rs.getInt("idGame"));
            g.setTitle(rs.getString("title"));
            g.setDescription(rs.getString("description"));
            g.setReleaseDate(rs.getString("releaseDate"));
            g.setPrice(rs.getDouble("price"));
            g.setIdCategory(rs.getInt("idCategory"));
            g.setIdDeveloper(rs.getInt("idDeveloper"));
            g.setStatus(rs.getInt("status"));
            list.add(g);
        }

        rs.close(); pstm.close(); conn.close(); conDB.close();
        return list;
    }

    // Buscar juegos por Desarrollador (Developer)
    public List<Game> getByDeveloper(int idDeveloper) throws SQLException {
        String sql = "SELECT * FROM game WHERE idDeveloper = ? AND status = 1;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, idDeveloper);
        ResultSet rs = pstm.executeQuery();

        List<Game> list = new ArrayList<>();
        while (rs.next()) {
            Game g = new Game();
            g.setIdGame(rs.getInt("idGame"));
            g.setTitle(rs.getString("title"));
            g.setDescription(rs.getString("description"));
            g.setReleaseDate(rs.getString("releaseDate"));
            g.setPrice(rs.getDouble("price"));
            g.setIdCategory(rs.getInt("idCategory"));
            g.setIdDeveloper(rs.getInt("idDeveloper"));
            g.setStatus(rs.getInt("status"));
            list.add(g);
        }

        rs.close(); pstm.close(); conn.close(); conDB.close();
        return list;
    }

    // 4. UPDATE
    public boolean update(Game g) throws SQLException {
        String sql = "UPDATE game SET title = ?, description = ?, releaseDate = ?, price = ?, idCategory = ?, idDeveloper = ?, status = ? WHERE idGame = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setString(1, g.getTitle());
        pstm.setString(2, g.getDescription());
        pstm.setString(3, g.getReleaseDate());
        pstm.setDouble(4, g.getPrice());
        pstm.setInt(5, g.getIdCategory());
        pstm.setInt(6, g.getIdDeveloper());
        pstm.setInt(7, g.getStatus());
        pstm.setInt(8, g.getIdGame());
        
        int rows = pstm.executeUpdate();
        
        pstm.close();
        conn.close();
        conDB.close();
        
        return rows > 0;
    }

    // 5. DELETE (Lógico: cambia estatus a 0 para no destruir datos relacionales crudos)
    public boolean delete(int id) throws SQLException {
        String sql = "UPDATE game SET status = 0 WHERE idGame = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, id);
        int rows = pstm.executeUpdate();
        
        pstm.close();
        conn.close();
        conDB.close();
        
        return rows > 0;
    }
    
    public List<Game> getByPlatform(int idPlatform) throws SQLException {
        // Consulta con JOIN para filtrar juegos a través de la tabla intermedia
        String sql = """
                     SELECT g.* FROM game g
                     INNER JOIN game_platform gp ON g.idGame = gp.idGame
                     WHERE gp.idPlatform = ? AND g.status = 1;
                     """;

        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        pstm.setInt(1, idPlatform);
        ResultSet rs = pstm.executeQuery();

        List<Game> list = new ArrayList<>();

        while (rs.next()) {
            Game g = new Game();
            g.setIdGame(rs.getInt("idGame"));
            g.setTitle(rs.getString("title"));
            g.setDescription(rs.getString("description"));
            g.setReleaseDate(rs.getString("releaseDate"));
            g.setPrice(rs.getDouble("price"));
            g.setIdCategory(rs.getInt("idCategory"));
            g.setIdDeveloper(rs.getInt("idDeveloper"));
            g.setStatus(rs.getInt("status"));
            list.add(g);
        }

        rs.close();
        pstm.close();
        conn.close();
        conDB.close();

        return list;
    }
}
