package nd5.uzduotis4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[][] matrica = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrica[i][j] = in.nextInt();
            }
        }

        for (int i = 0; i < n; i++) {
            matrica[i][i] = 0;
            matrica[i][n - 1 - i] = 0;
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j > 0) System.out.print(" ");
                System.out.print(matrica[i][j]);
            }
            System.out.println();
        }
    }
}
