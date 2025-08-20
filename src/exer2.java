import java.util.Scanner;
public class exer2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a quantidade de elementos: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        System.out.print("Digite os elementos do array: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        if (isPalindromo(a)) {
            System.out.println("O array é palíndromo");
        } else {
            System.out.println("O array não é palíndromo");
        }
    }
    static boolean isPalindromo(int[] a) {
        int n = a.length;
        for (int i = 0; i < n / 2; i++) {
            if (a[i] != a[n - 1 - i]) {
                return false;
            }
        }
        return true;
    }
}
