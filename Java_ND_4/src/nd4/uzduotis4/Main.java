package nd4.uzduotis4;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws IOException {
        String tekstas = Files.readString(Path.of("duomenys.txt")).trim();
        Scanner in = new Scanner(tekstas);

        // Vienos eilutės pavyzdyje kiekis nenurodytas.
        if (tekstas.contains("\n") || tekstas.contains("\r")) {
            int n = in.nextInt();
            if (n == 0) {
                System.out.println(0);
                return;
            }
        }

        int kiekis = 0;
        int ankstesnis = in.nextInt();
        while (in.hasNextInt()) {
            int dabartinis = in.nextInt();
            if (dabartinis < ankstesnis) kiekis++;
            ankstesnis = dabartinis;
        }
        System.out.println(kiekis);
    }
}
