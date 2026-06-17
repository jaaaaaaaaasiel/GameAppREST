package org.gamesapp.controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.gamesapp.connection.MySQLConnection;
import org.gamesapp.models.GamePlatform;

public class ControllerGamePlatform {

    // Vincular un juego con una plataforma
    public GamePlatform addPlatformToGame(GamePlatform gp) throws SQLException {
        String sql = "INSERT INTO game_platform (idGame, idPlatform) VALUES (?, ?);";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
        
        pstm.setInt(1, gp.getIdGame());
        pstm.setInt(2, gp.getIdPlatform());
        
        pstm.executeUpdate();
        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            gp.setIdGamePlatform(rs.getInt(1));
        }
        
        rs.close();
        pstm.close();
        conn.close();
        conDB.close();
        
        return gp;
    }

    // Romper la vinculación (Eliminar relación física en la tabla puente)
    public boolean removePlatformFromGame(int idGame, int idPlatform) throws SQLException {
        String sql = "DELETE FROM game_platform WHERE idGame = ? AND idPlatform = ?;";
        MySQLConnection conDB = new MySQLConnection();
        Connection conn = conDB.open();
        PreparedStatement pstm = conn.prepareStatement(sql);
        
        pstm.setInt(1, idGame);
        pstm.setInt(2, idPlatform);
        int rows = pstm.executeUpdate();
        
        pstm.close();
        conn.close();
        conDB.close();
        
        return rows > 0;
    }
}
