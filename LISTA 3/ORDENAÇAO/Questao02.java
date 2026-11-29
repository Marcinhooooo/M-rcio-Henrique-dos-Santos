import java.util.Scanner;

public class Questao02 {
    public static void selectionSort(double[] v) {
        int n = v.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (v[j] < v[minIdx]) {
                    minIdx = j;
                }
            }
            double temp = v[minIdx];
            v[minIdx] = v[i];
            v[i] = temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int s = sc.nextInt();

        for (int i = 1; i <= s; i++) {
            int n = sc.nextInt();
            double[] precos = new double[n];
            for (int j = 0; j < n; j++) {
                precos[j] = sc.nextDouble();
            }

            selectionSort(precos);

            System.out.print("Precos ordenados da secao " + i + ":");
            for (double preco : precos) {
                System.out.printf(" %.2f", preco);
            }
            System.out.printf("\nPreco mais barato da secao %d: %.2f\n", i, precos[0]);
            System.out.printf("Preco mais caro da secao %d: %.2f\n", i, precos[n - 1]);
        }
    }
}