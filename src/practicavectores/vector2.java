/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicavectores;

import java.util.Scanner;

/**
 *
 * @author PC
 */
public class vector2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            Scanner lector=new Scanner (System.in);
        int[] num = new int[8];
        int i,acum=0,posicion;
        System.out.println("Ingrese los numeros: ");
        for (i = 0; i < 8;i++){
            num[i]=lector.nextInt();
        }
        System.out.println("¿Que número desea ver?");
        posicion=lector.nextInt();
        acum=acum+num[posicion-1];
        System.out.println("El número en la posicion "+posicion+" es: "+num[posicion-1]);
    }
    
}
