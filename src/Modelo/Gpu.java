package Modelo;

import java.util.Date;

public class Gpu extends Producto {

    private String modelo;
    private int memoria;

    public Gpu(String modelo, int memoria, int codigo, String nombre, int precio, Date fechaLanzamiento, Proveedor proveedor) {
        super(codigo, nombre, precio, fechaLanzamiento, proveedor);
        this.modelo = modelo;
        this.memoria = memoria;
    }

    public Gpu() {
    }

   

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getMemoria() {
        return memoria;
    }

    public void setMemoria(int memoria) {
        this.memoria = memoria;
    }

    @Override
    public String toString() {
        return super.toString() + "Gpu{" + "modelo=" + modelo + ", memoria=" + memoria + '}';
    }

    @Override
    public int calcularDcto() {
        int dcto = (int) Math.round(super.getPrecio() * desc_GPU);
        return dcto;
    }
    
    public int totalAPagar(){
        int totalAPagar = super.getPrecio()+super.calcularIVA()-calcularDcto();
        return totalAPagar;
    }

}
