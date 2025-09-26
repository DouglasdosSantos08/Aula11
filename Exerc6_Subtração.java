
package Aula11_Matriz;

import java.util.Scanner;


public class Exerc6_Subtração {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
 
         int[][] matriz = {
            {4,6,4},
            {4,8,6},
            {8,6,4}
                
            
        };
         
           int[][] matriz2 = {
            {2,4,4},
            {2,4,6},
            {8,2,2}
                
            
        };
         
         
        System.out.println("Primeira Matriz");
          for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length;  j++) {
                System.out.print(matriz[i][j]+" | ");
            }
            System.out.println();
            
          }
          
            System.out.println("Segunda Matriz");
          for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2[i].length;  j++) {
                System.out.print(matriz2[i][j]+" | ");
               
            }
            System.out.println();
         
          }
          System.out.println("Subtração de Ambas Matrizes");
          for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2[i].length;  j++) {
                System.out.print(matriz[i][j] - matriz2[i][j]+" | ");
               
            }
            System.out.println();   
              
          
    }
    
}

}     
    
