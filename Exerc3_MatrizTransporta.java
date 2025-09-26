
package Aula11_Matriz;

import java.util.Scanner;


public class Exerc3_MatrizTransporta {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
  
        int[][] matriz = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
                
            
        };
        System.out.println("Matriz Original");
          for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length;  j++) {
                System.out.print(matriz[i][j]+"");
            }
            System.out.println();
            
          }
            System.out.println("Matriz Transposta");
          for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length;  j++) {
                System.out.print(matriz[j][i]+"");
            }
            System.out.println();
            
          }
    }
    
}
