/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.funbox.dao;

import br.com.senac.funbox.dto.UsuarioDTO;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class UsuarioDAO {
    
    Connection conn = null;
    PreparedStatement stmt = null;
    
    public void cadastrarUsuario(UsuarioDTO usuario) {
        String sql = """
            INSERT INTO usuario
                (nome, email, senha, cpf, data_nascimento, telefone, endereco, tipo_usuario)
                     VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                     """;
        
        try {
            conn = new ConexaoDAO().conectarDB();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.setString(3, usuario.getSenha());
            stmt.setString(4, usuario.getCPF());
            stmt.setDate(5, Date.valueOf(usuario.getDataNascimento()));
            stmt.setString(6, usuario.getTelefone());
            stmt.setString(7, usuario.getEndereco());
            stmt.setString(8, usuario.getTipoUsuario());
            
            stmt.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "Usuário cadastrado com sucesso!");
        } catch (SQLException err) {
            JOptionPane.showMessageDialog(null, "Houve um erro ao cadastrar o usuário! " + err.getMessage());
        }
    }
    
    public void autenticar (String email, char[] senha) {
        String sql = """
                     SELECT * FROM usuario WHERE email = ? AND senha = ?
                     """;
        
        try {
            conn = new ConexaoDAO().conectarDB();
            stmt = conn.prepareStatement(sql);
            
            stmt.setString(1, email);
            stmt.setString(2, String.valueOf(senha));
            
            ResultSet rs = stmt.executeQuery();
            
            if(rs.next()) {
                UsuarioDTO usuario = new UsuarioDTO();
                
                usuario.setId(rs.getInt("id"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setCPF(rs.getString("cpf"));
                usuario.setDataNascimento(rs.getDate("data_nascimento").toLocalDate());
                usuario.setEndereco(rs.getString("endereco"));
                usuario.setTelefone(rs.getString("telefone"));
                usuario.setTipoUsuario(rs.getString("tipo_usuario"));
                
                SessaoUsuarioDAO.setUsuario(usuario);
            }
        } catch (SQLException err) {
            JOptionPane.showMessageDialog(null, "Houve um erro ao fazer login! " + err.getMessage());
        }
    }
}
