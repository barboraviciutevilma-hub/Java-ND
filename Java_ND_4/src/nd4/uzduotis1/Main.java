package nd4.uzduotis1;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        BigDecimal p = new BigDecimal(in.next().replace(',', '.'));
        BigDecimal s = new BigDecimal(in.next().replace(',', '.'));
        BigDecimal m = new BigDecimal(in.next().replace(',', '.'));

        if (s.compareTo(p) >= 0) {
            System.out.println("k = 0");
        } else if (m.signum() <= 0) {
            System.out.println("Sutaupyti nepavyks.");
        } else {
            BigDecimal k = p.subtract(s).divide(m, 0, RoundingMode.CEILING);
            System.out.println("k = " + k);
        }
    }
}
