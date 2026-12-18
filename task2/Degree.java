package task2;

import java.util.Scanner;

class Degree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = 3;
        int a[][] = new int[n][n];

        System.out.println("Enter Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("90 Degree Clockwise Rotation:");

        for (int j = 0; j < n; j++) {
            for (int i = n - 1; i >= 0; i--) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}