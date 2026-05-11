package ForEach_Vetor;
import java.util.Scanner;

public class exercicio2 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        String[] cidades = new String[5];

        for (int i = 0; i < 5; i++) {
            System.out.print("Digite o nome da " + (i + 1) + "ª cidade: ");
            cidades[i] = leitor.next();
        }

        System.out.println("/nCidades registadas:");
        for (String cidade : cidades) {
            System.out.println(cidade);
        }
        leitor.close();
    }
}