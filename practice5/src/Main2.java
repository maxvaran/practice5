import java.util.Scanner;
import java.util.Locale;

public class Main2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        double a = 0.3;
        double b = 0.9;

        System.out.print("Введите x: ");
        double x = sc.nextDouble();

        double f;

        if (x > -3 && x < 2) {
            f = Math.sqrt(a * x + 2);
        } else if (x == 2) {
            f = Math.abs(Math.cos(2 * x));
        } else if (x > 2) {
            f = 3 * x * x + b * x + 1;
        } else {
            System.out.println("Функция не определена при данном x");
            return;
        }

        System.out.println("f(x) = " + f);
    }
}
