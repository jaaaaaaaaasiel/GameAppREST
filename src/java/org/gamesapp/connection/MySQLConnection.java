
package org.gamesapp.connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class MySQLConnection {
    Connection conn;
    
    //Método para establecer conexión con MySQL
    public Connection open(){
        
        // Declaramos variables para credenciales
        String user = "root";
        String password = "proyectoFinaliOS@6to0";
        String dbName = "GamesApp";
        String url = "jdbc:mysql://127.0.0.1:3306/" + dbName;
        String  parametros = "?useSSL=false&useUnicode=true&characterEncoding=utf-8";
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url+parametros, user, password);
            return conn;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public void close(){
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
            
}

