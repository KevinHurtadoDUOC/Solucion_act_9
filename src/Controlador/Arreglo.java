package Controlador;

import Modelo.*;
import java.util.ArrayList;

public class Arreglo {

    private ArrayList<Producto> lista = new ArrayList<>();

    public Arreglo() {
    }

    //Agregar
    public boolean agregarProducto(Producto p) {
        for (Producto producto : lista) {
            if (producto.getCodigo() == p.getCodigo()) {
                System.out.println("El producto ya existe");
                return false;
            }
        }
        lista.add(p);
        System.out.println("Producto agregado correctamente");
        return true;
    }

    //Eliminar
    public boolean eliminarProducto(Producto p) {
        for (Producto producto : lista) {
            if (producto.getCodigo() == p.getCodigo()) {
                System.out.println("El producto ha sido eliminado");
                return true;
            }
        }
        lista.add(p);
        System.out.println("Producto no encontrado");
        return false;
    }

    //Buscar
    public void buscarProducto(int cod) {
        for (Producto p : lista) {
            if (p.getCodigo() == cod) {
                System.out.println("Nombre: " + p.getNombre());
                System.out.println("Precio: " + p.getPrecio());
                if (p instanceof Cpu) {
                    System.out.println("Tipo de producto: CPU");
                }
                if (p instanceof Gpu) {
                    System.out.println("Tipo de producto: GPU");
                }
                System.out.println("Proveedor: " + p.getProveedor().getNombre());
                System.out.println("Proveedor: " + p.getProveedor().getPais());
            }
        }
    }

    //Mostrar lista
    public void mostrarLista() {
        int i = 1;
        for (Producto p : lista) {
            System.out.println("Nombre: " + p.getNombre());
            System.out.println("Precio: " + p.getPrecio());
            if (p instanceof Cpu) {
                System.out.println("Tipo de producto: CPU");
            }
            if (p instanceof Gpu) {
                System.out.println("Tipo de producto: GPU");
            }
            System.out.println("Proveedor: " + p.getProveedor().getNombre());
            System.out.println("Proveedor: " + p.getProveedor().getPais());
            System.out.println("********************************");
            System.out.println("********************************");

            i++;
        }
    }
}
