package ForEach_Vetor;
import java.util.Scanner;

public class exercicio1 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] numeros = new int[10];
        int soma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = leitor.nextInt();
        }

        for (int n : numeros) {
            soma += n;
        }

        System.out.println("Soma total: " + soma);
        leitor.close();
    }
}
