/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.conexaobd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author 825149027
 */
public class ConnectionFactory {
    
    private final String URL = "jdbc:mysql://localhost:3306/db_pessoas";
    private final String USER = "root";
    private final String PASS = "anima123";
    
    public Connection createConnection(){
        try{
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            return conn;
        }
        catch(SQLException exc){
            System.out.println("Erro ao criar conexão: " + exc.getMessage());
            return null;
        }
    }
}
