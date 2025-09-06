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
public class vector4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
            Scanner lector=new Scanner (System.in);
        int[] num = new int[10];
        int i, par=0,impar=0;
        System.out.println("Ingrese los numeros: ");
        for (i = 0; i < 10;i++){
            num[i]=lector.nextInt();
        }
        for (i = 0;i < 10;i++){
            if(num[i]%2==0){
               par++; 
            }else{
                impar++;
            }
        }
        System.out.println("Cantidad de numero pares ingresados: "+par);
        System.out.println("Cantidad de numeros impares ingresados: "+impar);
    }
    
}
