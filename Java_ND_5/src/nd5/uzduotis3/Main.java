package nd5.uzduotis3;

import java.util.Scanner;

public class Main {
    static String vidurkis(long suma, long kiekis) {
        if (kiekis == 0) return "N/A";
        if (suma % kiekis == 0) return Long.toString(suma / kiekis);
        return Double.toString((double) suma / kiekis);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int dalykai = in.nextInt();
        int studentai = in.nextInt();
        long[] sumos = new long[studentai];
        long bendra = 0;
        int suZemuPazymiu = 0;

        for (int i = 0; i < studentai; i++) {
            boolean turiZema = false;
            for (int j = 0; j < dalykai; j++) {
                int pazymys = in.nextInt();
                sumos[i] += pazymys;
                if (pazymys < 5) turiZema = true;
            }
            if (turiZema) suZemuPazymiu++;
            bendra += sumos[i];
        }

        System.out.println("Student averages:");
        long geriausia = sumos[0];
        for (long suma : sumos) {
            System.out.println(vidurkis(suma, dalykai));
            if (suma > geriausia) geriausia = suma;
        }

        System.out.println();
        System.out.println("Group average:");
        System.out.println(vidurkis(bendra, (long) dalykai * studentai));

        System.out.println();
        System.out.println("Highest-performing student:");
        for (int i = 0; i < studentai; i++) {
            if (sumos[i] == geriausia) System.out.println(i + 1);
        }

        System.out.println();
        System.out.println("Students with at least one grade below 5:");
        if (suZemuPazymiu == 0) System.out.println("None");
        else System.out.println(suZemuPazymiu);
    }
}
