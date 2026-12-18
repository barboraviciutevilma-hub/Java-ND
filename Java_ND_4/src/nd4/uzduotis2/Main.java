package nd4.uzduotis2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int lyginiai = 0;
        int nelyginiai = 0;
        System.out.println("Įveskite sveikuosius skaičius po vieną. Baigti – 0.");
        while (true) {
            int x = in.nextInt();
            if (x == 0) break;
            if (x % 2 == 0) {
                lyginiai++;
            } else {
                nelyginiai++;
            }
        }
        System.out.println("Lyginiai skaičiai: " + lyginiai);
        System.out.println("Nelyginiai skaičiai: " + nelyginiai);
    }
}
