/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trabajo.practico.pkg2.programacion.enzo.medina;

/**
 *
 * @author Enzo
 */
import java.util.Scanner;
public class Ejercicio8 {

    public static double calcularPrecioFinal(double precioBase, double impuesto, double descuento) {
        return precioBase + (precioBase * impuesto / 100) - (precioBase * descuento / 100);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el precio base del producto: ");
        double base = scanner.nextDouble();
        System.out.print("Ingrese el impuesto en porcentaje: ");
        double imp = scanner.nextDouble();
        System.out.print("Ingrese el descuento en porcentaje: ");
        double desc = scanner.nextDouble();

        double precioFinal = calcularPrecioFinal(base, imp, desc);
        System.out.println("El precio final del producto es: " + precioFinal);
    }
}
