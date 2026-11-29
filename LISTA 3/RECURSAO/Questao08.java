import java.util.Scanner;

public class Questao08 {
    public static int somaN(int n) {
        if (n <= 1) {
            return n;
        }
        return n + somaN(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(somaN(n));
    }
}