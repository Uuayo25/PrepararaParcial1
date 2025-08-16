
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author castillo
 */
public class RP1MasaCorporal {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        double peso, altura, imc;
        
        System.out.print("Ingrese su peso (kg): ");
        peso = lector.nextDouble();
        System.out.print("Ingrese su altura (m): ");
        altura = lector.nextDouble();
        
        imc = peso / (altura * altura);
        
        System.out.println("IMC: " + imc);
        
        if (imc < 18.5) System.out.println("Bajo peso");
        else if (imc < 24.9) System.out.println("Peso normal");
        else if (imc < 29.9) System.out.println("Sobrepeso");
        else System.out.println("Obesidad");
    }
}