
package com.mycompany.carritodecompras;

import com.mycompany.carritodecompras.Registros.Producto;
import java.util.ArrayList;

/**
 *
 * @author User
 */
public class Carritodecompras {

    public static void main(String[] args) {
        Producto producto1 = new Producto(1, "Sal", 300);
        Producto producto2 = new Producto(2, "Aceite", 400);
        
        ArrayList<Producto>carrito=new ArrayList<>();
        carrito.add(producto1);//0
        carrito.add(producto2);//1
        carrito.add(producto2);//2
        carrito.remove(1);
        carrito.set(1, producto1);
        for (Producto p:carrito){
            System.out.println("Producto"+p);
        }
    }
}
