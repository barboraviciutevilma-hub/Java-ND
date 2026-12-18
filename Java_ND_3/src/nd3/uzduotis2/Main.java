package nd3.uzduotis2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if (n < 1) {
            System.out.println("Įveskite teigiamą skaičių.");
            return;
        }
        int kiekis = 0;
        System.out.println("Lyginiai skaičiai:");
        for (long i = 2; i <= n; i += 2) {
            if (kiekis > 0) System.out.print(" ");
            System.out.print(i);
            kiekis++;
        }
        System.out.println();
        System.out.println("Skaičius: " + kiekis);
    }
}
