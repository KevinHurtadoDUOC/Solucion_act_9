import Controlador.*;
import Modelo.*;
import java.util.Date;
import java.text.SimpleDateFormat;

public class Main {

    public static void main(String[] args) {

        try {
            
            Arreglo lista = new Arreglo();
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            /*
            *  dd = dia     |  hh = hora
            *  MM = mes     |  mm = minutos
            *  yyyy= año    |  ss = segundos
            *
            */
            Proveedor p1 = new Proveedor("Zotac", "Austria");
            Proveedor p2 = new Proveedor("MSI", "Alemania");

            Gpu g1 = new Gpu("RTX4060", 10, 100, "GPU NVIDIA RTX 4060", 400000, sdf.parse("01-01-2002"), p2);
            Gpu g2 = new Gpu("RTX5060", 16, 300, "GPU NVIDIA RTX 5060", 600000, sdf.parse("01-01-2025"), p2);
            
            Cpu c1 =new Cpu(true, "LGA1151", 200, "Intel I7 7700K", 300000, sdf.parse("29-08-2022"), p1);
            Cpu c2 =new Cpu(true, "PGA1151", 200, "Intel I3 3700K", 80000, sdf.parse("29-08-2014"), p1);
            
            lista.agregarProducto(g1);
            lista.agregarProducto(g2);
            lista.agregarProducto(c1);
            lista.agregarProducto(c2);
            
            lista.mostrarLista();
            
            
            
        } catch (Exception e){
            System.err.println("Error consola: "+e);
        }

    }

}
