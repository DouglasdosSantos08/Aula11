
package Aula11_Matriz;

import java.util.Scanner;


public class Exerc4_SomadorDiagonais {
    
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
 
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
           System.out.println("Matriz Original");
          for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length;  j++) {
                System.out.print(matriz[i][j]+"");
            }
            System.out.println();

       
        }
         int somaPrincipal = 0;
        int somaSecundaria = 0;

        for (int i = 0; i < 3; i++) {
            somaPrincipal += matriz[i][i];        
            somaSecundaria += matriz[i][2 - i];  

      
    }
          System.out.println("Soma da diagonal principal: " + somaPrincipal);
        System.out.println("Soma da diagonal secundária: " + somaSecundaria);
}
}
