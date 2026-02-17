/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.funbox.dto;

import java.sql.Date;


public class PedidoDTO {
    private int id;
    private Date data;
    private String status;
    private double valorTotal;
    private int id_usuario;
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public Date getData() {
        return data;
    }
    
    public void setData(Date data) {
        this.data = data;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public double getValorTotal() {
        return valorTotal;
    }
    
    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
    
    public int getUsuarioId(){
        return id_usuario;
    }
    
    public void setUsuarioId(int id_usuario) {
        this.id_usuario = id_usuario;
    }
}
