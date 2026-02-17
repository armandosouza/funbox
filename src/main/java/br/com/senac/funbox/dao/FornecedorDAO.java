/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.funbox.dao;

import br.com.senac.funbox.dto.FornecedorDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author Vaio
 */
public class FornecedorDAO {
    Connection conn;
    PreparedStatement stmt;
    ResultSet rs;
    
    public List<FornecedorDTO> listarFornecedoresBox() {
        List<FornecedorDTO> lista = new ArrayList<>();
        
        String sql = "SELECT id, nome FROM fornecedor";
        
        try {
            conn = new ConexaoDAO().conectarDB();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while(rs.next()) {
                FornecedorDTO fornecedor = new FornecedorDTO();
                fornecedor.setId(rs.getInt("id"));
                fornecedor.setNome(rs.getString("nome"));
            }
        } catch(SQLException err) {
            JOptionPane.showMessageDialog(null, "Houve um erro ao listar os fornecedores! " + err.getMessage());
        }
        
        return lista;
    }
}
