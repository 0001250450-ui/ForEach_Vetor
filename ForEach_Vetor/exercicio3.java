package ForEach_Vetor;
import java.util.Scanner;

public class exercicio3 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] vetor = new int[15];
        int pares = 0;

        for (int i = 0; i < 15; i++) {
            System.out.print("Digite o valor " + (i + 1) + ": ");
            vetor[i] = leitor.nextInt();
        }

        for (int num : vetor) {
            if (num % 2 == 0) {
                pares++;
            }
        }

        System.out.println("Total de números pares: " + pares);
        leitor.close();
    }
}
