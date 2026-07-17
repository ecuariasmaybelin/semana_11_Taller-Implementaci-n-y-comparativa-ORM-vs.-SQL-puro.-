package com.taller.jdbc;

import java.util.List;
import java.util.Scanner;

/**
 * Clase principal para la implementacion JDBC puro.
 * Permite listar, crear y eliminar productos directamente desde la consola.
 * Mide el tiempo de la operacion LISTAR.
 */
public class Main {

    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        System.out.println("========================================");
        System.out.println("  CRUD JDBC - Gestion de Productos");
        System.out.println("========================================");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Listar productos");
            System.out.println("2. Crear producto");
            System.out.println("3. Eliminar producto");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    long inicio = System.nanoTime();
                    List<Producto> productos = dao.listarTodos();
                    long fin = System.nanoTime();

                    System.out.println("\n--- LISTA DE PRODUCTOS ---");
                    if (productos.isEmpty()) {
                        System.out.println("No hay productos registrados.");
                    } else {
                        for (Producto p : productos) {
                            System.out.printf("ID: %d | Nombre: %-40s | Precio: $%.2f%n",
                                    p.getId(), p.getNombre(), p.getPrecio());
                        }
                        System.out.println("\nTotal de productos: " + productos.size());
                    }
                    System.out.println("\nTiempo consulta JDBC: " + (fin - inicio) + " ns");
                    break;

                case 2:
                    System.out.print("Nombre del producto: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Precio: ");
                    double precio = scanner.nextDouble();

                    Producto nuevo = new Producto(nombre, precio);
                    if (dao.crear(nuevo)) {
                        System.out.println("Producto creado exitosamente.");
                    } else {
                        System.out.println("Error al crear el producto.");
                    }
                    break;

                case 3:
                    System.out.print("ID del producto a eliminar: ");
                    int idEliminar = scanner.nextInt();
                    if (dao.eliminar(idEliminar)) {
                        System.out.println("Producto eliminado exitosamente.");
                    } else {
                        System.out.println("No se pudo eliminar el producto. Verifique el ID.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}
