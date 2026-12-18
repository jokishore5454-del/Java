package task2;
import java.util.Scanner;

class array {

    static int insert(int a[], int n, int pos, int num) {
        for (int i = n; i >= pos; i--) {
            a[i] = a[i - 1];
        }
        a[pos - 1] = num;
        return n + 1;
    }

    static int delete(int a[], int n, int pos) {
        for (int i = pos - 1; i < n - 1; i++) {
            a[i] = a[i + 1];
        }
        return n - 1;
    }

    static void display(int a[], int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a[] = new int[10];
        int n = 5;

        System.out.println("Enter 5 Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("\n1. Insert");
        System.out.println("2. Delete");
        System.out.println("3. Display");
        System.out.print("Enter Choice: ");
        int ch = sc.nextInt();

        switch (ch) {
            case 1:
                System.out.print("Enter Position: ");
                int pos = sc.nextInt();

                System.out.print("Enter Element: ");
                int num = sc.nextInt();

                if (pos >= 1 && pos <= n + 1 && n < a.length) {
                    n = insert(a, n, pos, num);
                    display(a, n);
                } else {
                    System.out.println("Invalid Position");
                }
                break;

            case 2:
                System.out.print("Enter Position: ");
                pos = sc.nextInt();

                if (pos >= 1 && pos <= n) {
                    n = delete(a, n, pos);
                    display(a, n);
                } else {
                    System.out.println("Invalid Position");
                }
                break;

            case 3:
                display(a, n);
                break;

            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
