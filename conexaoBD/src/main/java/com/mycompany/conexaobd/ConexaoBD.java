/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.conexaobd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author 825149027
 */
public class ConexaoBD {

    public static void main(String[] args) {
        
        List<Pessoa> pessoasList = new ArrayList<>();
        
        ConnectionFactory cf = new ConnectionFactory();
        PessoaDAO dao = new PessoaDAO();
        
        String option = JOptionPane.showInputDialog("Selecione uma opção: \n1: selecionar pessoas.\n2: atualizar pessoa.\n3: inserir pessoa.");
        
        switch(option){
            case "1" -> {
                pessoasList = dao.getPessoas(cf.createConnection());

            }
            case "2" -> {
                Pessoa pessoa = Pessoa.createPessoaUpdate();
                dao.updatePessoa(cf.createConnection(), pessoa);
            }
            case "3" -> {
                Pessoa pessoa = Pessoa.createPessoaInsert();
                dao.insertPessoa(cf.createConnection(), pessoa);
            }
        }
        
        for(Pessoa p : pessoasList){
            System.out.println(p.toString());
        }
    }
}
