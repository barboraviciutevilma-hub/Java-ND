package nd5.uzduotis1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        double[] spinduliai = new double[n];
        for (int i = 0; i < n; i++) {
            spinduliai[i] = Double.parseDouble(in.next().replace(',', '.'));
        }

        double didziausias = spinduliai[0];
        int kiekis = 0;
        for (double r : spinduliai) {
            if (r > didziausias) {
                didziausias = r;
                kiekis = 1;
            } else if (r == didziausias) {
                kiekis++;
            }
        }
        if (didziausias == (long) didziausias) {
            System.out.print((long) didziausias);
        } else {
            System.out.print(didziausias);
        }
        System.out.println(" - " + kiekis);
    }
}
