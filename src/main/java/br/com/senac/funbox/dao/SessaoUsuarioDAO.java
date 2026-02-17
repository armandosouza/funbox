/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.funbox.dao;

import br.com.senac.funbox.dto.UsuarioDTO;


public class SessaoUsuarioDAO {
    private static UsuarioDTO usuarioLogado;
    
    public static void setUsuario(UsuarioDTO usuario) {
        usuarioLogado = usuario;
    }
    
    public static UsuarioDTO getUsuario() {
        return usuarioLogado;
    }
    
    public static void deslogar() {
        usuarioLogado = null;
    }
}
