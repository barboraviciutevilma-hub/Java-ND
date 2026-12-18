package uzduotis1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int v = in.nextInt();
        int n = in.nextInt();
        if (v < 0 || n <= 0) {
            System.out.println("Patikrinkite knygų ir lankytojų skaičių.");
            return;
        }
        double k = v * 12.0 / n;
        System.out.println("k = " + k);
    }
}
