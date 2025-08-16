
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author castillo
 */
public class RP1Gasolina {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int clave;
        double litros,precio = 0;
        
        System.out.print("Ingrese clave de gasolina (1, 2 o 3): ");
        clave = lector.nextInt();
        System.out.print("Ingrese litros consumidos: ");
        litros = lector.nextDouble();
        
        if (clave == 1)precio = 30.50;
        else if (clave == 2)precio = 32.40;
        else if (clave == 3)precio = 35.00;
        else {
            System.out.println("Clave inválida");
            return;
        }
        
        double total = litros*precio;
        System.out.println("Total a pagar: Q" + total);
    }
}