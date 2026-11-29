import java.util.Scanner;

public class Questao03 {
    public static void bubbleSortDecrescente(int[] v) {
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (v[j] < v[j + 1]) {
                    int temp = v[j];
                    v[j] = v[j + 1];
                    v[j + 1] = temp;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] avaliacoes = new int[n];
        for (int i = 0; i < n; i++) {
            avaliacoes[i] = sc.nextInt();
        }

        bubbleSortDecrescente(avaliacoes);

        System.out.print("Avaliacoes ordenadas:");
        for (int nota : avaliacoes) {
            System.out.print(" " + nota);
        }
        System.out.println("\nMelhor avaliacao: " + avaliacoes[0]);
        System.out.println("Pior avaliacao: " + avaliacoes[n - 1]);
    }
}