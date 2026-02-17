/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.funbox.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;


public class ConexaoDAO {
    public Connection conectarDB() {
        Connection conn = null;
        
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost/funbox?user=root&password=cavalohp21");
        } catch (SQLException err) {
            JOptionPane.showMessageDialog(null, "Erro ao se conectar ao banco de dados! " + err.getMessage());
        }
        
        return conn;
    }
}
