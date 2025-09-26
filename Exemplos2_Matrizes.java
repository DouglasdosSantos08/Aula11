
package Aula11_Matriz;

public class Exemplos2_Matrizes {
    
    public static void main(String[] args) {
        
        
       int numero = 5; //recebendo so um valor 
        
       int[] numeros = {1,2,3,4,5}; // fila
       
       int [][] matriz = new int [3][3]; // 3 linhas e 3 colunas
       
//      [0,0,0]
//       [0,0,0]
//        [0,0,0]
//      
//        [linha][coluna]
//        
//       valor do indice 0 1 2 3 4 5 ...
//         valor da posição 1 2 3 4 5 6 ...
//       
//         matriz[0] [0]; //primeira linha, primeira coluna
//        matriz[1] [2];  //segunda linha, terceira coluna

// matriz[0] [0] = 10;
     //   System.out.println(matriz [0][0]);
   
double [][] notas = {
    {7,5,8,0,9,0}, // notas do aluno 1
    {5,5,6,0,7,0}  // notas do aluno 2
    
};
  
        for (int i = 0; i < notas.length; i++) {
            double soma = 0;
          for (int j = 0; j < notas[i].length; j++) {
              soma = soma + notas [i] [j];
              
            
          }  
          double media = soma / notas[i].length;
            System.out.println("média do aluno "+(i+1)+ ":"+media);
            
            
        }
// concluimos
//vetor -> fila (1D)
//matriz -> tabela (2d) (3d)
                 
                 
    }
    
}
