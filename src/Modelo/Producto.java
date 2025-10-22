package Modelo;

import Interfaces.IProducto;
import java.util.Date;

abstract public class Producto implements IProducto{
    protected int codigo;
    protected String nombre;
    protected int precio;
    protected Date fechaLanzamiento;
    protected Proveedor proveedor;

    public Producto() {
    }

    public Producto(int codigo, String nombre, int precio, Date fechaLanzamiento, Proveedor proveedor) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.fechaLanzamiento = fechaLanzamiento;
        this.proveedor = proveedor;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getPrecio() {
        return precio;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }

    public Date getFechaLanzamiento() {
        return fechaLanzamiento;
    }

    public void setFechaLanzamiento(Date fechaLanzamiento) {
        this.fechaLanzamiento = fechaLanzamiento;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    @Override
    public String toString() {
        return "Producto{" + "codigo=" + codigo + ", nombre=" + nombre + ", precio=" + precio + ", fechaLanzamiento=" + fechaLanzamiento + ", proveedor=" + proveedor + '}';
    }
    
    @Override
    public int calcularIVA() {
        int ivaAPagar = (int) Math.round(getPrecio()*iva);
        return ivaAPagar;
    }

}

    