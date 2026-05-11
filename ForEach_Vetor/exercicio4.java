package ForEach_Vetor;
import java.util.Scanner;
public class exercicio4 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double[] notas = new double[8];

        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a " + (i + 1) + "ª nota: ");
            notas[i] = leitor.nextDouble();
        }

        for (double nota : notas) {
            if (nota < 5.0) {
                System.out.println("Alerta: Nota " + nota + " está abaixo da média permitida!");
            }
        }
        leitor.close();
    }
}

