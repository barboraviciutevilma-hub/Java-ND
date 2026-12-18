package nd3.uzduotis3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if (n < 0 || n > 12) {
            System.out.println("Įveskite skaičių nuo 0 iki 12.");
            return;
        }
        int faktorialas = 1;
        for (int i = 2; i <= n; i++) {
            faktorialas *= i;
        }
        System.out.println(faktorialas);
    }
}
