package nd4.uzduotis3;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        File failas = new File("data.txt");
        if (!failas.isFile()) failas = new File("duomenys.txt");

        int kiekis = 0;
        try (Scanner in = new Scanner(failas)) {
            int n = in.nextInt();
            for (int i = 0; i < n; i++) {
                if (in.nextInt() < 0) kiekis++;
            }
        }
        if (kiekis == 0) {
            System.out.println("Neigiamos temperatūros neužfiksuotos");
        } else {
            System.out.println(kiekis);
        }
    }
}
