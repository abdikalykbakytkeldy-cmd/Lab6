import java.util.Scanner;

public class Lab6 {

    // 1. Площадь прямоугольника
    static double rectangleArea(double w, double h) {
        return w * h;
    }

    // 2. Чётность числа
    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    // 3. Перегрузка max
    static int max(int a, int b) {
        return a > b ? a : b;
    }

    static double max(double a, double b) {
        return a > b ? a : b;
    }

    // 4. Факториал (рекурсия)
    static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }

    // 5. Степень (рекурсия)
    static int power(int a, int b) {
        if (b == 0) return 1;
        return a * power(a, b - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Задание 1
        System.out.print("Ширина: ");
        double w = sc.nextDouble();
        System.out.print("Высота: ");
        double h = sc.nextDouble();
        System.out.println("Площадь = " + rectangleArea(w, h));

        // Задание 2
        System.out.print("Число: ");
        int n = sc.nextInt();
        System.out.println(isEven(n) ? "Чётное" : "Нечётное");

        // Задание 3
        System.out.println("max int = " + max(3, 7));
        System.out.println("max double = " + max(2.5, 4.1));

        // Задание 4
        System.out.print("Факториал числа: ");
        int f = sc.nextInt();
        System.out.println("Факториал = " + factorial(f));

        // Задание 5
        System.out.print("Основание: ");
        int a = sc.nextInt();
        System.out.print("Степень: ");
        int b = sc.nextInt();
        System.out.println("Результат = " + power(a, b));
    }
}