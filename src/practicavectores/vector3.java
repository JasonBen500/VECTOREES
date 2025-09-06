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
public class vector3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            Scanner lector=new Scanner (System.in);
        int[] num = new int[6];
        int i;
        System.out.println("Ingrese los numeros: ");
        for (i = 0; i < 6;i++){
            num[i]=lector.nextInt();
        }
        for (i=5;i>0;i--){
            System.out.println(num[i]);
        }
    }
    
}
