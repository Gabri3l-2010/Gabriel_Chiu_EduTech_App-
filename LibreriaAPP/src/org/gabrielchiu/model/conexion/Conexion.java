package org.gabrielchiu.model.conexion;

import java.sql.Connection;
import java.sql.DriveManager;
import java.sql.SQLException;

public class Conexion {
    //string de conexion: URL, USER, PASSWORD -> static
    //URL: driver, host, db, config..
    private static String URL= 
            "jdbc:mysql://localhost:3306/libreriadb_in4cm?serverTimezone=UTC";
    private static String USER = "IN4CM";
    private static String PASSWORD = "#NdimAM4" ;
    
    public static Connection conectar(){
        Connection conexion = null;
        
        try {
               Class.forName("com.mysql.cj.jdbc.Driver")
               conexion = DriveManager.getConnection(URL, USER, PASSWORD)
                       
                       
                       
        
        } catch (ClassNotFoudException e) {
            System.err.print("ERROR: no hat driver");
        }catch (SQLException eSQL){
            System.err.print("ERROR: no se pudo conectar a la DB" + ex.getMessage());
        }
       
        
        return conexion;
    }
    
    
}
