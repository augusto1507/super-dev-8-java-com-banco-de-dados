/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.conexao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author 096268
 */
public class Conexao {
            private static final String URL = "jdbc:postgresql://localhost:5432/f1";
    private static final String USUARIO = "postgres";
    private static final String SENHA = "guto150709";
    
    public static Connection abrir() throws SQLException{
        return DriverManager.getConnection(URL,USUARIO,SENHA);
                
    }}
