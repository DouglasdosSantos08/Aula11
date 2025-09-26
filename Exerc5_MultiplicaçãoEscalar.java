
package Aula11_Matriz;

import java.util.Scanner;


public class Exerc5_MultiplicaçãoEscalar {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
  
     int[][] matriz = {
            {1, 2, 3},
            {5, 5, 7},
            {3, 4, 2}
        };

        System.out.println("Matriz Original:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        System.out.print("Informe o número escalar: ");
        int escalar = sc.nextInt();

        System.out.println("Matriz Multiplicada:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                matriz[i][j] *= escalar;
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }

        
    }
}
