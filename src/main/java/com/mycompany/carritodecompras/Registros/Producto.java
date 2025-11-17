/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.carritodecompras.Registros;

/**
 *
 * @author User
 */
public record Producto(int id, String nombre, double precio) {
    public Producto{
        if(precio<0){
            System.out.println("No existen precios negativos");
        }
    }
}
