
package Aula11_Matriz;

import java.util.Scanner;

public class Exerc1_SomadorElementos {
    
    public static void main(String[] args) {
        
         Scanner sc = new Scanner(System.in);
        int[][] matriz = new int[3][3];


        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]:"); //Elemento [1][1]
                matriz[i][j] = sc.nextInt();
            }
        }

	
        System.out.println("Matriz");
        for (int[] linha : matriz) {
            for (int elemento : linha) {
                System.out.print(elemento + " | ");
            }
            System.out.println();
        }

      
        for (int i = 0; i < 3; i++) {
            int somaLinha = 0;
            int somaColuna = 0;
            for (int j = 0; j < 3; j++) {
                somaLinha += matriz[i][j];
                somaColuna += matriz[j][i];
            }
            System.out.println("\nSoma da linha " + (i + 1) + " : " + somaLinha);
            System.out.println("Soma da coluna " + (i + 1) + " : " + somaColuna);
        }
    }
}