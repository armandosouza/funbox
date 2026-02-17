/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.funbox.dao;

import br.com.senac.funbox.dto.ProdutoDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class ProdutoDAO {
    
    Connection conn;
    PreparedStatement prep;
    
    public void cadastrarProduto(ProdutoDTO produto) {
        String sql = """
                     INSERT INTO produto 
                        (nome, preco, quantidade, categoria, observacoes, id_fornecedor) 
                        VALUES (?, ?, ?, ?, ?, ?)
                     """;
        
        conn = new ConexaoDAO().conectarDB();
        
        try {
            prep = conn.prepareStatement(sql);
            prep.setString(1, produto.getNome());
            prep.setDouble(2, produto.getPreco());
            prep.setInt(3, produto.getQuantidade());
            prep.setString(4, produto.getCategoria());
            prep.setString(5, produto.getObservacoes());
            prep.setInt(6, produto.getFornecedorId());
            
            prep.executeQuery();
            
            JOptionPane.showMessageDialog(null, "Produto " + produto.getNome() + " cadastrado com sucesso!");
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
    
    public void deletarProduto(int id) {
        String sql = "DELETE FROM produto WHERE id = ?";
        
        try {
            conn = new ConexaoDAO().conectarDB();
            prep = conn.prepareStatement(sql);
            
            prep.setInt(1, id);
            
            int produtoDeletado = prep.executeUpdate();
            if(produtoDeletado > 0) {
                JOptionPane.showMessageDialog(null, "Produto deletado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "Não foi encontrado esse produto!");
            }
        } catch(SQLException err) {
            JOptionPane.showMessageDialog(null, "Houve um erro ao deletar o produto! " + err.getMessage());
        }
    }
}
