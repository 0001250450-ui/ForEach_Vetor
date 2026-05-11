package ForEach_Vetor;
import java.util.Scanner;

public class exercicio9 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        char[] letras = new char[20];
        int vogais = 0;

        for (int i = 0; i < 20; i++) {
            System.out.print("Caractere " + (i + 1) + ": ");
            letras[i] = leitor.next().toLowerCase().charAt(0);
        }

        for (char c : letras) {
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vogais++;
            }
        }

        System.out.println("Total de vogais encontradas: " + vogais);
        leitor.close();
    }
}
