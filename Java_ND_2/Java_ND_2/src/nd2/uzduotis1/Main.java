package nd2.uzduotis1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Įveskite metus: ");
        int metai = in.nextInt();
        if (metai >= 1896 && (metai - 1896) % 4 == 0) {
            int numeris = (metai - 1896) / 4 + 1;
            System.out.println("Olimpiniai metai. Žaidynių numeris: " + numeris);
        } else {
            System.out.println("Tai ne olimpiniai metai.");
        }
    }
}
