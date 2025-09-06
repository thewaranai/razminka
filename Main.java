import java.util.Scanner;

public class Main {
    // Сложение
    public static int slojenie(int a, int b) {
        int result = 0;
        for (int i = 0; i < b; i++) {
            result += a;
        }
        return result;
    }
    // Рекурсия
    public static int recursia(int a, int b) {
        if (b == 0) return 0;
        return a + recursia(a, b - 1);
    }
    // Быстрая рекурсия
    public static int fastrecursia(int a, int b) {
        if (b == 0) return 0;
        if (b % 2 == 0) {
            return fastrecursia(a + a, b / 2);
        } else {
            return a + fastrecursia(a, b - 1);
        }
    }
    // Битовые операции
    public static int bitoperacii(int a, int b) {
        int result = 0;
        while (b > 0) {
            if ((b & 1) == 1) {
                result += a;
            }
            a <<= 1;
            b >>= 1;
        }
        return result;
    }
    // Метод main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите первое число: ");
        int a = sc.nextInt();
        System.out.print("Введите второе число: ");
        int b = sc.nextInt();
        System.out.println("Результат Сложения: " + slojenie(a, b));
        System.out.println("Результат Рекурсии: " + recursia(a, b));
        System.out.println("Результат Битовых операций: " + bitoperacii(a, b));
        System.out.println("Результат Быстрой рекусрии: " + fastrecursia(a, b));
    }
}