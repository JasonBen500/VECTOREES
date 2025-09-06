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
public class PRACTICAVECTORES {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner lector=new Scanner (System.in);
        int[] num = new int[5];
        int i;
        System.out.println("Ingrese los numeros: ");
        for (i = 0; i < 5;i++){
            num[i]=lector.nextInt();
        }
        System.out.println("Los numeros ingresados son: "+num[0]+"-"+num[1]+"-"+num[2]+"-"+num[3]+"-"+num[4]);
    }
    
}
