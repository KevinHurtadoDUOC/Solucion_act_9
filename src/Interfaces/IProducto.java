/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Interfaces;

/**
 *
 * @author Kevin
 */
public interface IProducto {
    static double iva = 0.19;
    static double desc_CPU = 0.15;
    static double desc_GPU = 0.08;

    public int calcularIVA();
    
    public int calcularDcto();
    
    
}
