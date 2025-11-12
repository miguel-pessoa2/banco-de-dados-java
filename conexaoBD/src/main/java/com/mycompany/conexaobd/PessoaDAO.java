/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.conexaobd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author 825149027
 */
public class PessoaDAO {
    
    public void insertPessoa(Connection conn, Pessoa p){
        
        String sql = "insert into tb_pessoa (nome, fone, email) values (?, ?, ?);";
        try(PreparedStatement ps = conn.prepareStatement(sql); conn;){
            ps.setString(1, p.getNome());
            ps.setString(2, p.getFone());
            ps.setString(3, p.getEmail());
            
            ps.executeUpdate();
            
        }
        catch(SQLException exc){
            System.out.println("Erro ao inserir pessoa: " + exc.getMessage());
            
        }

    }
    
    public void updatePessoa(Connection conn, Pessoa p){
        
        String sql = "update tb_pessoa set nome = ?, fone = ?, email = ? where id = ?;";        
        try(PreparedStatement ps = conn.prepareStatement(sql); conn;){
            ps.setString(1, p.getNome());
            ps.setString(2, p.getFone());
            ps.setString(3, p.getEmail());
            ps.setInt(4, p.getId());
            
            ps.executeUpdate();
        }
        
        catch(SQLException exc){
            System.out.println("Erro ao atualizar pessoa: " + exc.getMessage());
        }
    }
    
    public ArrayList getPessoas(Connection conn){
        
        ArrayList<Pessoa> pessoasList = new ArrayList<>();
        String sql = "select * from tb_pessoa;";
        
        try(PreparedStatement ps = conn.prepareStatement(sql); ){
          ResultSet rs = ps.executeQuery();
          
            while(rs.next()){
                Pessoa pessoa  = new Pessoa(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("fone"),
                rs.getString("email")
              );
              
                pessoasList.add(pessoa);
            }    
            
            return pessoasList;
        }
        catch(SQLException exc){
            System.out.println("Erro ao resgatar pessoas: " + exc.getMessage());
            return null;
        }
    }
    
    public void deletePessoa(Connection conn, int id){
        
        String sql = "delete from tb_pessoa where id = ?;";
        try(PreparedStatement ps = conn.prepareStatement(sql); conn;){
            ps.setInt(1, id);
            ps.executeUpdate();
        }
        catch(SQLException exc){
            System.out.println("Erro ao deletar pessoa: " + exc.getMessage());
        }
    }
}
    
