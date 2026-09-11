/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.dao;

import com.conexao.Conexao;
import com.modelo.Equipe;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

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
    
    public void delete (int id) throws SQLException{
        String sql = "DELETE FROM equipes WHERE id = ?";
        
        try(Connection conexao = Conexao.abrir()){
           PreparedStatement executor = conexao.prepareStatement(sql);
           executor.setInt(1, id);
           executor.executeUpdate();
        }
    }
    
    public void editar (Equipe equipe) throws SQLException{
        String sql = "UPDATE equipes SET nome = ? WHERE id = ?";
        
        try(Connection conexao = Conexao.abrir()){
            PreparedStatement executor = conexao.prepareStatement(sql);
            executor.setString(1, equipe.getNome());
            executor.setInt(2, equipe.getId());
            executor.executeUpdate();
        }
    }
    
    public ArrayList <Equipe> consultarTodos() throws SQLException{
        String sql = "SELECT id, nome FROM equipes";
        
        try (Connection conexao = Conexao.abrir()){
            Statement executor = conexao.createStatement();
            executor.execute(sql);
            
            ResultSet dados = executor.getResultSet();
            
            ArrayList<Equipe> equipes = new ArrayList();
            
            while(dados.next()){
                Equipe equipe = new Equipe();
                
                equipe.setId(dados.getInt(1));
                equipe.setNome(dados.getString(2));
                
                equipes.add(equipe);
            }
            return equipes;
            
        }
        
    }
    
    
}
