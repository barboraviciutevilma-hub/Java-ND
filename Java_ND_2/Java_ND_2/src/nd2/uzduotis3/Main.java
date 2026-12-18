package nd2.uzduotis3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Įveskite metus: ");
        int metai = in.nextInt();
        if (metai % 400 == 0 || (metai % 4 == 0 && metai % 100 != 0)) {
            System.out.println("Keliamieji metai.");
        } else {
            System.out.println("Nekeliamieji metai.");
        }
    }
}
