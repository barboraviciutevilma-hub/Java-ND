package uzduotis3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long x1 = in.nextLong();
        long y1 = in.nextLong();
        long x2 = in.nextLong();
        long y2 = in.nextLong();
        long plotis = Math.abs(x2 - x1);
        long aukstis = Math.abs(y2 - y1);
        long s = plotis * aukstis;
        long p = 2 * (plotis + aukstis);
        System.out.println("s = " + s);
        System.out.println("p = " + p);
    }
}
