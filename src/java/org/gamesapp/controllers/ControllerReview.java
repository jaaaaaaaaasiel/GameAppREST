package org.gamesapp.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import org.gamesapp.connection.MySQLConnection;
import org.gamesapp.models.Review;

public class ControllerReview {

    public Review save(Review r) throws SQLException {
        String sql = "INSERT INTO review (rating, comment, reviewDate, idGame, idUser) VALUES(?, ?, ?, ?, ?);";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
        
        pstm.setInt(1, r.getRating());
        pstm.setString(2, r.getComment());
        pstm.setString(3, r.getReviewDate());
        pstm.setInt(4, r.getIdGame());
        pstm.setInt(5, r.getIdUser());
        
        pstm.executeUpdate();
        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            r.setIdReview(rs.getInt(1));
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return r;
    }

    public List<Review> getAll() throws SQLException {
        String sql = "SELECT * FROM review;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        ResultSet rs = pstm.executeQuery();
        
        List<Review> list = new ArrayList<>();
        while (rs.next()) {
            Review r = new Review();
            r.setIdReview(rs.getInt("idReview"));
            r.setRating(rs.getInt("rating"));
            r.setComment(rs.getString("comment"));
            r.setReviewDate(rs.getString("reviewDate"));
            r.setIdGame(rs.getInt("idGame"));
            r.setIdUser(rs.getInt("idUser"));
            list.add(r);
        }
        
        rs.close(); pstm.close(); conn.close(); conDB.close();
        return list;
    }

    public boolean update(Review r) throws SQLException {
        String sql = "UPDATE review SET rating = ?, comment = ?, reviewDate = ?, idGame = ?, idUser = ? WHERE idReview = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, r.getRating());
        pstm.setString(2, r.getComment());
        pstm.setString(3, r.getReviewDate());
        pstm.setInt(4, r.getIdGame());
        pstm.setInt(5, r.getIdUser());
        pstm.setInt(6, r.getIdReview());
        
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM review WHERE idReview = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, id);
        int rows = pstm.executeUpdate();
        pstm.close(); conn.close(); conDB.close();
        return rows > 0;
    }
}
