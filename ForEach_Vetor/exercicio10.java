package ForEach_Vetor;
import java.util.Scanner;

public class exercicio10 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] numeros = {10, 5, 8, 10, 2, 10, 7, 3, 10, 1};
        int contador = 0;

        System.out.print("Digite um número para verificar quantas vezes ele aparece: ");
        int busca = leitor.nextInt();

        for (int n : numeros) {
            if (n == busca) {
                contador++;
            }
        }

        System.out.println("O número " + busca + " aparece " + contador + " vezes no vetor.");
        leitor.close();
    }
}
