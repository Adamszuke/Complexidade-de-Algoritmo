package Aula2;

import java.util.Scanner;

public class main {
    int[] vetor = new int[10];
    
    public main(){
        
    }
    
    public void preencherVetor(){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < vetor.length; i++){
            System.out.print("Vetor[" + i + "] = ");
            vetor[i] = sc.nextInt();
        }
    }

    public void exibirVetor(){
        System.out.println("Exibindo Vetor");
        for (int i = 0; i < this.vetor.length; i++){
            System.out.println("Vetor[" + i + "] = " + vetor[i]);
        }
        System.out.println("===========");
    }

    public void ordenarVetorCrescente() {
        for(int i = 0; i<this.vetor.length; i++){
            int aux;
            for (int j = 0; j<this.vetor.length-1; j++){
                if (this.vetor[j] > this.vetor[j+1]){
                    aux = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = aux;
                
                }
            }

        }    
    }
}
