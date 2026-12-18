package nd3.uzduotis5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int aukstis = in.nextInt();
        int plotis = in.nextInt();
        if (aukstis < 2 || plotis < 2) {
            System.out.println("Abu matmenys turi būti bent 2.");
            return;
        }
        for (int i = 0; i < aukstis; i++) {
            for (int j = 0; j < plotis; j++) {
                if (i == 0 || i == aukstis - 1 || j == 0 || j == plotis - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
