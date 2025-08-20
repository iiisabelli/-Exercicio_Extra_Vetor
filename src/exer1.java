import java.util.Scanner;

 public class exer1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de elementos: ");
        int n = sc.nextInt();

        int[] a = new int[n];
        System.out.print("Digite os elementos do array: ");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        if (isSerrilhado(a)) {
            System.out.println("O array é serrilhado");
        } else {
            System.out.println("O array não é serrilhado");
        }
    }
    static boolean isSerrilhado(int[] a) {
        int n = a.length;
        if (n <= 1) return true;

        int dir = Integer.compare(a[1], a[0]);
        if (dir == 0) return false;

        for (int i = 2; i < n; i++) {
            int ndir = Integer.compare(a[i], a[i - 1]);
            if (ndir == 0) return false;
            if (ndir == dir) return false;
            dir = ndir;
        }

        return true;
    }
}
