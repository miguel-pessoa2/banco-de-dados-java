/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.conexaobd;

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
        
        String option = JOptionPane.showInputDialog("""
                                                    Selecione uma opção: 
                                                    1: selecionar pessoas.
                                                    2: atualizar pessoa.
                                                    3: inserir pessoa.
                                                    4. deletar pessoa.""");
        
        switch(option){
            case "1" -> {
                pessoasList = dao.getPessoas(cf.createConnection());
                for(Pessoa p : pessoasList){
                    System.out.println(p.toString());
                }
            }
            case "2" -> {
                Pessoa pessoa = Pessoa.createPessoaUpdate();
                dao.updatePessoa(cf.createConnection(), pessoa);
            }
            case "3" -> {
                Pessoa pessoa = Pessoa.createPessoaInsert();
                dao.insertPessoa(cf.createConnection(), pessoa);
            }
            case "4" -> {
                int id = Integer.parseInt(JOptionPane.showInputDialog("Qual é o id do usuário a ser deletado?"));
                dao.deletePessoa(cf.createConnection(), id);
            }
            default -> JOptionPane.showMessageDialog(null, "Operação inválida");
        }
        
    }
}
