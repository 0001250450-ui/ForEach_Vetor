package ForEach_Vetor;
import java.util.Scanner;

public class exercicio7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double[] notas = new double[10];
        double soma = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            notas[i] = leitor.nextDouble();
        }

        for (double n : notas) {
            soma += n;
        }

        double media = soma / 10;
        int acimaDaMedia = 0;

        for (double n : notas) {
            if (n > media) acimaDaMedia++;
        }

        System.out.println("Média da turma: " + media);
        System.out.println("Alunos acima da média: " + acimaDaMedia);
        leitor.close();
    }
}