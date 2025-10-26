package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CajaRegistradora {
    private List<Producto> productos;
    private List<Venta> ventas;
    private Scanner scanner;

    public CajaRegistradora() {
        this.productos = new ArrayList<>();
        this.ventas = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar(){
        int opcion;

        do {
            System.out.println("-------Caja de Registradora-------");
            System.out.println("1. Agregar producto");
            System.out.println("2. Mostrar productos");
            System.out.println("3. Registrar venta");
            System.out.println("4. Ver historial de ventas");
            System.out.println("5. Salir");
            System.out.println("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); //LIMPIAR BUFFER

            switch (opcion) {
                case 1:
                    agregarProducto();
                    break;
                case 2:
                    mostrarProductos();
                    break;
                case 3:
                    registrarVenta();
                    break;
                case 4:
                    historialVentas();
                    break;
                case 5:
                    System.out.println("Adiós, gracias por usar la Caja de Registradora");
                    break;
                default:
                    System.out.println("Opción no válida");
                    break;
            }
        } while (opcion != 5);
    }

    private void agregarProducto(){
        System.out.println("-------Agregar producto-------");
        System.out.println("Nombre del producto: ");
        String nombre = scanner.nextLine();
        System.out.println("Precio del producto: ");
        double precio = scanner.nextDouble();
        System.out.println("Stock del producto: ");
        int stock = scanner.nextInt();

        productos.add(new Producto(nombre, precio, stock));
        System.out.println("Producto agregado correctamente :)");
    }

    private void mostrarProductos(){
        if (productos.isEmpty()){
            System.out.println("No hay productos en la caja");
            return;
        }
        System.out.println("-------Mostrar productos-------");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println((i + 1) + ". " + productos.get(i));
        }
    }

    private void registrarVenta(){
        if (productos.isEmpty()){
            System.out.println("No hay productos en la caja");
            return;
        }

        Venta venta = new Venta();

        while (true) {
            mostrarProductos();
            System.out.println("Seleccione el numero del producto (0 para terminar): ");
            int indice = scanner.nextInt();

            if (indice == 0) break;
            if (indice < 1 || indice > productos.size()) {
                System.out.println("El indice no es válido");
                continue;
            }

            Producto seleccionado = productos.get(indice - 1);
            System.out.println("Cantidad: ");
            int cantidad = scanner.nextInt();

            if (cantidad > seleccionado.getStock()){
                System.out.println("No hay suficiente stock");
                continue;
            }

            venta.agregarItem(new ItemVenta(seleccionado, cantidad));
            seleccionado.setStock(seleccionado.getStock() - cantidad);
            System.out.println("Producto agregado al carrito :)");
        }

        if (venta.calcularTotal() !=0.0) {
            venta.mostrarDetalle();
            ventas.add(venta);
            System.out.println("Venta registrada correctamente :)");
        } else {
            System.out.println("No hay productos en el carrito");
        }
    }

    public void historialVentas() {
        if (ventas.isEmpty()){
            System.out.println("No hay ventas registradas");
            return;
        }

        System.out.println("-------Historial de ventas-------");
        for (int i = 0; i < ventas.size(); i++) {
            System.out.println("Venta #" + (i+1));
            ventas.get(i).mostrarDetalle();
        }
    }
}
