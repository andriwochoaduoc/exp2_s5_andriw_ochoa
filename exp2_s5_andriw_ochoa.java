/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exp2_s5_andriw_ochoa;

import java.util.Scanner;

/**
 *
 * @author andri
 */
public class exp2_s5_andriw_ochoa {

    // Variables estáticas (globales)
    static String nombreTeatro = "Teatro Moro";
    static int capacidad = 100;
    static int entradasVendidas = 0;
    static double totalIngresos = 0.0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== " + nombreTeatro + " ===");
            System.out.println("Capacidad: " + capacidad);
            System.out.println("1. Venta de entradas");
            System.out.println("2. Promociones");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            if (opcion == 1) {
                // Variables locales para la compra
                String ubicacion;
                int edad;
                double precioBase = 0;
                double descuento = 0;
                double precioFinal;

                System.out.print("Ingrese ubicación (VIP, Platea, General): ");
                ubicacion = sc.next();

                // Precio según ubicación
                if (ubicacion.equalsIgnoreCase("VIP")) {
                    precioBase = 20000;
                } else if (ubicacion.equalsIgnoreCase("Platea")) {
                    precioBase = 15000;
                } else if (ubicacion.equalsIgnoreCase("General")) {
                    precioBase = 10000;
                } else {
                    System.out.println("Ubicación no válida.");
                    continue;
                }

                System.out.print("Ingrese su edad: ");
                edad = sc.nextInt();

                // Descuentos según edad
                if (edad < 25) {
                    descuento = precioBase * 0.10; // estudiante
                } else if (edad >= 60) {
                    descuento = precioBase * 0.15; // tercera edad
                }

                precioFinal = precioBase - descuento;

                // Actualizar variables globales
                entradasVendidas++;
                totalIngresos += precioFinal;

                // Mostrar resumen
                System.out.println("--- Resumen de compra ---");
                System.out.println("Ubicación: " + ubicacion);
                System.out.println("Precio base: $" + precioBase);
                System.out.println("Descuento: $" + descuento);
                System.out.println("Precio final: $" + precioFinal);

            } else if (opcion == 2) {
                System.out.println("Promociones disponibles:");
                System.out.println("- 10% para estudiantes (<25 años)");
                System.out.println("- 15% para tercera edad (>=60 años)");
            } else if (opcion != 3) {
                System.out.println("Opción no válida.");
            }

        } while (opcion != 3);

        System.out.println("Total de entradas vendidas: " + entradasVendidas);
        System.out.println("Total recaudado: $" + totalIngresos);
        System.out.println("¡Gracias por usar el sistema!");

        sc.close();
    }
}