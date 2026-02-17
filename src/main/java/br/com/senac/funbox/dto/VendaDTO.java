/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.senac.funbox.dto;

import java.sql.Date;


public class VendaDTO {
    private int id;
    private Date data;
    private double valorTotal;
    private int id_pedido;
    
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
    
    public double getValorTotal() {
        return valorTotal;
    }
    
    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }
    
    public int getPedidoId() {
        return id_pedido;
    }
    
    public void setPedidoId(int id_pedido) {
        this.id_pedido = id_pedido;
    }
}
