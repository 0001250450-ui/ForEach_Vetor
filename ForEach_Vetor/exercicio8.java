package ForEach_Vetor;
import java.util.Scanner;

public class exercicio8 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String[] palavras = new String[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Digite a " + (i + 1) + "ª palavra: ");
            palavras[i] = leitor.next();
        }

        System.out.println("\nPalavras com mais de 5 letras:");
        for (String p : palavras) {
            if (p.length() > 5) {
                System.out.println(p);
            }
        }
        leitor.close();
    }
}