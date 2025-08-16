
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author castillo
 */
public class RP1CalificacionYSuma {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        
        int c0_40 = 0, c41_70 = 0, c71_100 = 0;
        int s0_40 = 0, s41_70 = 0, s71_100 = 0;
        int totalNotas = 0, sumaTotal = 0;
        
        for (int i = 1; i <= 15; i++) {
            System.out.print("Ingrese calificacion " + i + ": ");
            int nota = lector.nextInt();
            
            totalNotas++;
            sumaTotal += nota;
            
            if (nota >= 0 && nota <= 40) {
                c0_40++;
                s0_40 += nota;
            } else if (nota >= 41 && nota <= 70) {
                c41_70++;
                s41_70 += nota;
            } else if (nota >= 71 && nota <= 100) {
                c71_100++;
                s71_100 += nota;
            }
        }
        
        System.out.println("Notas entre 0 y 40: " + c0_40 + " | Suma: " + s0_40);
        System.out.println("Notas entre 41 y 70: " + c41_70 + " | Suma: " + s41_70);
        System.out.println("Notas entre 71 y 100: " + c71_100 + " | Suma: " + s71_100);
        System.out.println("Notas totales: " + totalNotas);
        System.out.println("Suma total: " + sumaTotal);
        
        double prom71_100 = (c71_100 > 0) ? (double) s71_100 / c71_100 : 0;
        double promTotal = (double) sumaTotal / totalNotas;
        
        System.out.println("Promedio notas 71-100: " + prom71_100);
        System.out.println("Promedio total: " + promTotal);
    }
}