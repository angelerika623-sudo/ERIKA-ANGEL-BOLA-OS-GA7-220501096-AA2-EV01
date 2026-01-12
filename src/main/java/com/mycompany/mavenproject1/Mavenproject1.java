/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author ERIKA ANGEL BOLAÑOS
 */
public class Mavenproject1 {

    public static void main(String[] args) {
        String usuario="root";
        String pasword="";
        String url="jdbc:mysql://localhost:3306/mavenproject1";
        Connection conexion;
        Statement statement;
        ResultSet rs;
        
        try {
            conexion = DriverManager.getConnection(url, usuario, pasword);
            statement =conexion.createStatement();
            rs = statement.executeQuery("SELECT * FROM usuarios");
            while(rs.next()){
                System.out.println(rs.getString("nombre"));
            }
            
            // insercion de datos
            statement.execute("INSERT INTO `usuario` (`id`, `nombre`) VALUES (NULL, 'bolaños erika');");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM usuarios ");
            while(rs.next()){
                System.out.println(rs.getString("nombre"));
            }
            
            // actualizacion de datos
            statement.execute("UPDATE `usuario` SET `nombre` = 'erikica angelito' WHERE `usuario`.`id` = 3;");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM usuarios ");
            while(rs.next()){
                System.out.println(rs.getString("nombre"));
            } 
            
            // borrado o eliminacion de datos
            statement.execute("DELETE FROM usuario WHERE `usuario`.`id` = 2");
            System.out.println("");
            rs = statement.executeQuery("SELECT * FROM usuarios ");
            while(rs.next()){
                System.out.println(rs.getString("nombre"));
            } 
        } catch (SQLException ex) {
            Logger.getLogger(Mavenproject1.class.getName()).log(Level.SEVERE, null, ex);
        }
                
    }
}
