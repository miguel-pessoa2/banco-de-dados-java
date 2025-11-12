/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.conexaobd;

import javax.swing.JOptionPane;

/**
 *
 * @author 825149027
 */
public class Pessoa {

    private int id;
    private String nome;
    private String fone;
    private String email;
    
    Pessoa(int id, String nome, String fone, String email){
        this.id = id;
        this.nome = nome;
        this.fone = fone;
        this.email = email;
    }
    Pessoa(String nome, String fone, String email){
        this.id = 0;
        this.nome = nome;
        this.fone = fone;
        this.email = email;
    }
    
    public static Pessoa createPessoaUpdate(){
        int id = Integer.parseInt(JOptionPane.showInputDialog("Qual é o ID da pessoa?"));
        String nome = JOptionPane.showInputDialog("Qual será o nome da pessoa?");
        String fone = JOptionPane.showInputDialog("Qual será o telefone da pessoa?");
        String email = JOptionPane.showInputDialog("Qual será o email da pessoa?");
        
        return new Pessoa(id, nome, fone, email);
    }
    
    public static Pessoa createPessoaInsert(){
        String nome = JOptionPane.showInputDialog("Qual será o nome da pessoa?");
        String fone = JOptionPane.showInputDialog("Qual será o telefone da pessoa?");
        String email = JOptionPane.showInputDialog("Qual será o email da pessoa?");
        
        return new Pessoa(nome, fone, email);
    }
    
  
    @Override
    public String toString(){
        return ("ID: " + id + "\nNome: " + nome + "\nTelefone: " + fone + "\nEmail: " + email + "\n----------------------");
    }
    
    public int getId() {
    return id;
    }

    public String getNome() {
    return nome;
    }

    public String getFone() {
    return fone;
    }

    public String getEmail() {
    return email;
    }
}
