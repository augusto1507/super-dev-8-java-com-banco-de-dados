/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.proway.protify.dao;

import br.com.proway.protify.conexao.Conexao;
import br.com.proway.protify.modelo.Genero;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author 096268
 */
public class GeneroDAO {
    public void inserir(Genero genero) throws SQLException{
        String sql = "INSERT INTO generos (nome) VALUES (?)";
        
        try(Connection conexao = Conexao.abrir()){
            PreparedStatement executor = conexao.prepareStatement(sql);
            executor.setString(1, genero.getNome());
            executor.executeUpdate();
        }
    }
    
    public void delete(int id) throws SQLException{
        String sql = "DELETE FROM generos WHERE id = ?";
        
        try(Connection conexao = Conexao.abrir()){
            PreparedStatement executor = conexao.prepareStatement(sql);
            executor.setInt(1, id);
            
            executor.executeUpdate();
        }
    }
    
    public void editar(Genero genero) throws SQLException {
        String sql = "UPDATE generos SET nome = ? WHERE id = ?";
        
        try(Connection conexao = Conexao.abrir()){
            PreparedStatement executor = conexao.prepareStatement(sql);
            executor.setString(1, genero.getNome());
            executor.setInt(2, genero.getId());
            executor.executeUpdate();
        }
    }
}
