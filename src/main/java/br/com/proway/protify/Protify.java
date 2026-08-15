/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.com.proway.protify;

import br.com.proway.protify.conexao.Conexao;
import br.com.proway.protify.dao.GeneroDAO;
import br.com.proway.protify.modelo.Genero;

/**
 *
 * @author 096268
 */
public class Protify {

    public static void main(String[] args) {
        try {
            Genero genero = new Genero();
            genero.setNome("Pagode");
            
            GeneroDAO dao = new GeneroDAO();
            dao.inserir(genero);
            System.out.println("Genero cadastrado com sucesso");
        } catch(Exception e) {
            System.out.println("Ocorreu um erro ao inserir o genero");
            e.printStackTrace();
        }
    }
    
    
}
