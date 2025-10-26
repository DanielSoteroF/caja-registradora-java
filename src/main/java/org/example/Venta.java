package org.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Venta {
    private List<ItemVenta> items;
    private LocalDateTime fecha;

    public Venta() {
        this.items = new ArrayList<>();
        this.fecha = LocalDateTime.now();
    }

    public void agregarItem(ItemVenta item){
        items.add(item);
    }

    public double calcularTotal(){
        double total = 0;
        for (ItemVenta item : items) {
            total += item.getSubtotal();
        }
        return total;
    }

    public void mostrarDetalle(){
        System.out.println("-------Detalle de la venta-------");
        for (ItemVenta item : items) {
            System.out.println(item);
        }
        System.out.println("Total: S/" + calcularTotal());
        System.out.println("Fecha: " + fecha);
    }
}
