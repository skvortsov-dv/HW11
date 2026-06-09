import java.time.LocalDate;

public class B {
    public static void checkForNeedLiteOrNormalVersion(int os, int year) {
        int currentYear = LocalDate.now().getYear();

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
        checkForNeedLiteOrNormalVersion(0,2025);
        checkForNeedLiteOrNormalVersion(0,2026);
        checkForNeedLiteOrNormalVersion(0,2027);
    }
}
