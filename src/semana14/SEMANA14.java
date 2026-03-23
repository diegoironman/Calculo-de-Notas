/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana14;
import java.util.Scanner;

/**
 *
 * @author Diego Sánchez Gordón
 */
public class SEMANA14 {

    public static double calcularPromedio (double N1, double N2, double N3){
        double promedio =(N1 + N2 +N3)/3;
        return promedio;
    }
    /**
     * @param args the command line arguments
     */
    public static  void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Si las notas llevan decimales, ingresar con coma, GRACIAS");
        System.out.print("Ingrese Nota 1:");
        double Nota1 = sc.nextDouble();
        
        System.out.print("Ingrese Nota 2:");
        double Nota2 = sc.nextDouble();
        
        System.out.print("Ingrese Nota 3:");
        double Nota3 = sc.nextDouble();
        
        double resultado = calcularPromedio(Nota1, Nota2, Nota3);
        
        System.out.println("El promedio es: "+resultado);
        
        
    }
    
}
