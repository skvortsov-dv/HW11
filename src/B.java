import java.time.LocalDate;

public class B {
    public static void checkVersion(int os, int year) {
        int currentYear = 2015;

        if (os == 0 && currentYear > year) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (os == 0 && currentYear <= year) {
            System.out.println("Установите обычную версию приложения для iOS по ссылке");
        } else if (os == 1 && currentYear > year) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (os == 1 && currentYear <= year) {
            System.out.println("Установите обычную версию приложения для Android по ссылке");
        }
    }

    public static void main(String[] args) {
        checkVersion(0, 2025);
        checkVersion(0, 2026);
        checkVersion(0, 2027);
    }
}
