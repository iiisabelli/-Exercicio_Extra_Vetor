import java.util.Scanner;
public class exer3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a quantidade de elementos: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.print("Digite os elementos do array: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        System.out.print("Digite o número de rotações: ");
        int k = sc.nextInt();

        rotateArray(a, k);

        System.out.print("Array após " + k + " rotações: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
    static void rotateArray(int[] a, int k) {
        int n = a.length;
        k = k % n;

        if (k == 0) return;
        int[] temp = new int[n];
        for (int i = 0; i < k; i++) {
            temp[i] = a[n - k + i];
        }
        for (int i = 0; i < n - k; i++) {
            temp[k + i] = a[i];
        }
        for (int i = 0; i < n; i++) {
            a[i] = temp[i];
        }
    }
}

