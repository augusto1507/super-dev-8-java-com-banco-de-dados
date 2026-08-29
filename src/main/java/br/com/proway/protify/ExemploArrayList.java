/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.proway.protify;


import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ExemploArrayList {
   public void exemploArrayListSimple(){
       ArrayList<String> alunos = new ArrayList();
       alunos.add("Lorenzo");
       alunos.add("Mateus");
       alunos.add("Lucia");
       alunos.add("Mario");
       alunos.add("Pablo");
       
       //Alterar um registro no ArrayList
       alunos.set(1, "Matheus");
       
       //Remover um aluno da lista de alunos
       alunos.remove(3);
       
       //Descobrir a quantidade de elementos do ArrayList
       int quantidadeAlunos = alunos.size();
       
       //Obter o nome do primeiro aluno
       String nomePrimeiroAluno = alunos.get(0);
       
       JOptionPane.showMessageDialog(null, "Quantidade de alunos: " + quantidadeAlunos);
       
       JOptionPane.showMessageDialog(null, 
               "Alunos: \n"
                + nomePrimeiroAluno + "\n"
                + alunos.get(1) + "\n"
                + alunos.get(2) + "\n" 
                + alunos.get(3));
   };
   
   public void exemploArrayListObjeto(){
       Jogo gta6 = new Jogo();
       gta6.setNome("Grand Theft Auto");
       gta6.setPrecoUnitario(500);
       gta6.setQuantidade(1);
       
       ArrayList<Jogo> games = new ArrayList();
       games.add(gta6);
   
   
        Jogo fortnite = new Jogo();
        fortnite.setNome("Fortnyte");
        fortnite.setPrecoUnitario(0);
        fortnite.setQuantidade(1);
        games.add(fortnite);
        
        games.get(1).setNome("Fortnite");
        
        for (int i = 0; i < games.size(); i++){
            Jogo jogo = games.get(i);
            JOptionPane.showMessageDialog(null, 
                    "Jogo: " + jogo.getNome()
                    + "\nQuantidade: " + jogo.getQuantidade()
                    + "\nPreço unitário: " + jogo.getPrecoUnitario());
        }
           }
   
   public void exemplo01(){
       ArrayList<Double> pokemons = new ArrayList();
       pokemons.add(65.6);
       pokemons.add(150.34);
       pokemons.add(200.0);
       pokemons.add(10.0);
       
       pokemons.remove(1);
       pokemons.set(1, 210.0);
       int quantidadeElementos = pokemons.size();
       
       JOptionPane.showMessageDialog(null, 
               "Poderes: " +
                "\n" + pokemons.get(0) +
                "\n" + pokemons.get(1) +
                "\n" + pokemons.get(2));
   }
   
   public void exemplo02(){
       Pokemon charizard = new Pokemon();
       charizard.setNome("Charizard");
       charizard.setNumero(0007);
       
       ArrayList<Pokemon> pokemons = new ArrayList();
       pokemons.add(charizard);
       
       Pokemon squirtle = new Pokemon();
       squirtle.setNome("Squirtle");
       squirtle.setNumero(0007);
       pokemons.add(squirtle);
       
       Pokemon psyduck = new Pokemon();
       psyduck.setNome("Psyduck");
       psyduck.setNumero(0054);
       pokemons.add(psyduck);
       
       pokemons.get(0).setNumero(0006);
       
       
       
       
   }

    public static void main (String[] agrs) {
        new ExemploArrayList().exemploArrayListSimple();
    };

    private class Jogo{
        private String nome;
        private double precoUnitario;
        private int quantidade;

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public double getPrecoUnitario() {
            return precoUnitario;
        }

        public void setPrecoUnitario(double precoUnitario) {
            this.precoUnitario = precoUnitario;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(int quantidade) {
            this.quantidade = quantidade;
        }
        
        
    }
    
    private class Pokemon{
        private String nome;
        private int numero;

        public String getNome() {
            return nome;
        }

        public void setNome(String nome) {
            this.nome = nome;
        }

        public int getNumero() {
            return numero;
        }

        public void setNumero(int numero) {
            this.numero = numero;
        }
        
    }
    
   
    
    
    
    
}





