import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int year;
        int days;
        boolean x = true;
        int score = 0; 

        System.out.println("Введите год и количество дней в формате yyyy число");

        while (x) {
            System.out.println("Введите год");
            year = scanner.nextInt();
            System.out.println("Введите количество дней");
            days = scanner.nextInt();

            x = calc(year, days);

            if (x) {
                score++;
            }
        }

        System.out.println("Количество очков равно " + score);
    }

    public static boolean calc(int x, int y) {
        boolean isLeap = (x % 400 == 0) || (x % 4 == 0 && x % 100 != 0);
        int expectedDays = isLeap ? 366 : 365;

        return y == expectedDays;
    }
}