package nd3.uzduotis6;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if (n < 2) {
            System.out.println("Įveskite skaičių nuo 2.");
            return;
        }
        for (long i = 2; i <= n; i++) {
            boolean pirminis = true;
            for (long d = 2; d * d <= i; d++) {
                if (i % d == 0) {
                    pirminis = false;
                    break;
                }
            }
            if (pirminis) {
                if (i > 2) System.out.print(" ");
                System.out.print(i);
            }
        }
        System.out.println();
    }
}
