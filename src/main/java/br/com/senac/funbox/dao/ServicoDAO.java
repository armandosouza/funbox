/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.funbox.dao;

import br.com.senac.funbox.dto.ServicoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class ServicoDAO {
    Connection conn;
    PreparedStatement prep;
    
    public void cadastrarServico(ServicoDTO servico) {
        String sql = """
                     INSERT INTO servico 
                        (nome, preco, categoria, local, observacoes, id_fornecedor) 
                        VALUES (?, ?, ?, ?, ?, ?)
                     """;
        
        conn = new ConexaoDAO().conectarDB();
        
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, servico.getNome());
            prep.setDouble(2, servico.getPreco());
            prep.setString(3, servico.getCategoria());
            prep.setString(4, servico.getLocal());
            prep.setString(5, servico.getObservacoes());
            prep.setInt(6, servico.getFornecedorId());
            
            prep.executeQuery();
            
            JOptionPane.showMessageDialog(null, "Produto " + servico.getNome() + " cadastrado com sucesso!");
        } catch(SQLException err) {
            JOptionPane.showMessageDialog(null, "Houve um erro ao cadastrar o produto!");
        } finally {
            try {
                conn.close();
                prep.close();
            } catch (SQLException ex) {
            }
        }
    }
    
    public void deletarServico(int id) {
        String sql = "DELETE FROM servico WHERE id = ?";
        
        try {
            conn = new ConexaoDAO().conectarDB();
            prep = conn.prepareStatement(sql);
            
            prep.setInt(1, id);
            
            int servicoDeletado = prep.executeUpdate();
            if(servicoDeletado > 0) {
                JOptionPane.showMessageDialog(null, "Serviço deletado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "Não foi encontrado esse serviço!");
            }
        } catch(SQLException err) {
            JOptionPane.showMessageDialog(null, "Houve um erro ao deletar o serviço! " + err.getMessage());
        }
    }
}
