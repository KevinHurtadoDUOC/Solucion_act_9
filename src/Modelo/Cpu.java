/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Modelo;

import java.util.Date;

/**
 *
 * @author Kevin
 */
public class Cpu extends Producto {

    private boolean ventilador;
    private String socket;

    public Cpu() {
    }

    public Cpu(boolean ventilador, String socket, int codigo, String nombre, int precio, Date fechaLanzamiento, Proveedor proveedor) {
        super(codigo, nombre, precio, fechaLanzamiento, proveedor);
        this.ventilador = ventilador;
        this.socket = socket;
    }

    public boolean isVentilador() {
        return ventilador;
    }

    public void setVentilador(boolean ventilador) {
        this.ventilador = ventilador;
    }

    public String getSocket() {
        return socket;
    }

    public void setSocket(String socket) {
        this.socket = socket;
    }

    @Override
    public String toString() {
        return super.toString() + "Cpu{" + "ventilador=" + ventilador + ", socket=" + socket + '}';
    }

    @Override
    public int calcularDcto() {
        int dcto = (int) Math.round(super.getPrecio() * desc_CPU);
        return dcto;
    }

    public int totalAPagar() {
        int totalAPagar = super.getPrecio() + super.calcularIVA() - calcularDcto();
        return totalAPagar;
    }

}
