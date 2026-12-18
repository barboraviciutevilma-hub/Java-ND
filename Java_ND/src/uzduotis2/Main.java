package uzduotis2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int ilgis = in.nextInt();
        int plotis = in.nextInt();
        double kaina = Double.parseDouble(in.next().replace(',', '.'));
        if (ilgis <= 0 || plotis <= 0 || kaina < 0) {
            System.out.println("Patikrinkite matmenis ir kainą.");
            return;
        }
        double suma = 1.05 * ilgis * plotis * kaina;
        System.out.printf(java.util.Locale.ROOT, "Suma = %.2f EUR%n", suma);
    }
}
