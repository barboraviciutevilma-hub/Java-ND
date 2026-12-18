package nd3.uzduotis4;

public class Main {
    public static void main(String[] args) {
        for (int n = 10; n <= 99; n++) {
            int desimtys = n / 10;
            int vienetai = n % 10;
            int apverstas = vienetai * 10 + desimtys;
            if (desimtys * 2 == vienetai && apverstas == n + 36) {
                System.out.println(n);
                break;
            }
        }
    }
}
