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
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        char categoria = scanner.next().toUpperCase().charAt(0);
        
        double descuentoPorcentaje = 0;

        switch (categoria) {
            case 'A': descuentoPorcentaje = 10; break;
            case 'B': descuentoPorcentaje = 15; break;
            case 'C': descuentoPorcentaje = 20; break;
            default: System.out.println("Categoría no válida.");
        }
        
        if (descuentoPorcentaje > 0) {
            double precioFinal = precio - (precio * descuentoPorcentaje / 100);
            System.out.println("Precio Original: " + precio);
            System.out.println("Descuento aplicado: " + (int)descuentoPorcentaje + "%");
            System.out.println("Precio final: " + precioFinal);
        }
    }
}
