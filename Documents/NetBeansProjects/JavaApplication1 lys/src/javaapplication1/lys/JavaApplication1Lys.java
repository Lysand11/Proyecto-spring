/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1.lys;

/**
 *
 * @author Lysand11
 */ 
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
public class JavaApplication1Lys {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        String usuario = "root";
        String password = "";
        String url = "jdbc:mysql://localhost:3306/casualcore";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        
        
        
        try {
            // TODO code application logic here

            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(JavaApplication1Lys.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        try {
            conexion = DriverManager.getConnection (url,usuario,password);
            statement = conexion.createStatement();
           //inserta 1 fila para el user, con nombre y password//
          
           // statement.executeLargeUpdate("INSERT INTO USUARIO (USERNAME, USERPASSWORD) VALUES ('Fabian', 'F112')");
            statement.executeUpdate("UPDATE USUARIO SET USERNAME = 'Fact' WHERE userid = 7");
         rs=statement.executeQuery("SELECT * FROM USUARIO");
         rs.next ();
         do{
             System.out.println(rs.getInt ("userid")+":" + rs.getString("USERNAME"));
         }while(rs.next());
                    
            
        } catch (SQLException ex) {
            Logger.getLogger(JavaApplication1Lys.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }
    
}
