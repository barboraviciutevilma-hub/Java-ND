package uzduotis4;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double a = Double.parseDouble(in.next().replace(',', '.'));
        double b = Double.parseDouble(in.next().replace(',', '.'));
        double c = Double.parseDouble(in.next().replace(',', '.'));

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("Iš šių kraštinių trikampio sudaryti negalima.");
            return;
        }

        // Herono formulė
        double p = (a + b + c) / 2;
        double plotas = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        System.out.println("Plotas = " + plotas);
    }
}
