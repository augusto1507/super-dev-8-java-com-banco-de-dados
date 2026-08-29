/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dao;

import com.conexao.Conexao;
import com.modelo.Equipe;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author 096268
 */
public class EquipeDAO {
    public void inserir(Equipe equipe) throws SQLException{
        String sql = "INSERT INTO equipes (nome) VALUES (?)";
        
        try(Connection conexao = Conexao.abrir()){
            PreparedStatement executor = conexao.prepareStatement(sql);
            executor.setString(1, equipe.getNome());
            executor.executeUpdate();
        }
    }
    
    
}
