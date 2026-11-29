import java.util.Scanner;

public class Questao01 {
    public static void insertionSort(int[] v) {
        for (int i = 1; i < v.length; i++) {
            int chave = v[i];
            int j = i - 1;
            while (j >= 0 && v[j] > chave) {
                v[j + 1] = v[j];
                j--;
            }
            v[j + 1] = chave;
        }
    }

    public static double calcularMediana(int[] v) {
        int n = v.length;
        if (n % 2 != 0) {
            return v[n / 2];
        } else {
            return (v[(n / 2) - 1] + v[n / 2]) / 2.0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p = sc.nextInt();

        for (int i = 1; i <= p; i++) {
            int n = sc.nextInt();
            int[] vendas = new int[n];
            for (int j = 0; j < n; j++) {
                vendas[j] = sc.nextInt();
            }

            insertionSort(vendas);
            double mediana = calcularMediana(vendas);

            System.out.print("Vendas ordenadas do produto " + i + ":");
            for (int v : vendas) {
                System.out.print(" " + v);
            }
            System.out.println("\nMediana das vendas do produto " + i + ": " + mediana);
        }
    }
}