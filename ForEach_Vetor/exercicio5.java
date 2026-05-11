package ForEach_Vetor;
import java.util.Scanner;
public class exercicio5 {
    public static void main(String[] args) {
        int[] base = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("--- Tabuada do 5 ---");
        for (int valor : base) {
            System.out.println("5 x " + valor + " = " + (5 * valor));
        }
    }
}


