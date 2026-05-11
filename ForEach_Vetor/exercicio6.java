package ForEach_Vetor;
import java.util.Scanner;

public class exercicio6 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] valores = new int[12];

        for (int i = 0; i < 12; i++) {
            System.out.print("Digite o " + (i + 1) + "º valor: ");
            valores[i] = leitor.nextInt();
        }

        int maior = valores[0];
        int menor = valores[0];

        for (int v : valores) {
            if (v > maior) maior = v;
            if (v < menor) menor = v;
        }

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);
        leitor.close();
    }
}
