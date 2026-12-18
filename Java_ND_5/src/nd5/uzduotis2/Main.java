package nd5.uzduotis2;

import java.util.Scanner;

public class Main {
    static String vidurkis(long suma, long kiekis) {
        if (kiekis == 0) return "N/A";
        if (suma % kiekis == 0) return Long.toString(suma / kiekis);
        return Double.toString((double) suma / kiekis);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[] namai = new int[n];
        for (int i = 0; i < n; i++) {
            namai[i] = in.nextInt();
        }

        long kaire = 0;
        long desine = 0;
        for (int i = 0; i < n; i++) {
            if ((i + 1) % 2 == 1) kaire += namai[i];
            else desine += namai[i];
        }
        System.out.println("Total residents: " + (kaire + desine));
        System.out.println("Residents on the left: " + kaire);
        System.out.println("Residents on the right: " + desine);
        System.out.println("Average per house on the left: " + vidurkis(kaire, (n + 1) / 2));
        System.out.println("Average per house on the right: " + vidurkis(desine, n / 2));
    }
}
