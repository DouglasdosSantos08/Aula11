
package Aula11_Matriz;

import java.util.Scanner;


public class Exerc2_Matriz_Identidade {
    
    public static void main(String[] args) {
     
        Scanner sc = new Scanner(System.in);
        int[][] matriz = {
            {1,0,0},
            {0,1,0},
            {0,0,1}
                
            
        };
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length;  j++) {
                System.out.print(matriz[i][j]+"");
            }
            System.out.println();
            
            
        }
  

    }
}