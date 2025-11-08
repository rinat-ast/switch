//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задание №1");
        int clientOs = 0;
        if (clientOs == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке.");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке.");
        }
        System.out.println("Задание №2");
        int myDeviseYear = 2020;
        int clientDeviceYear = 2015;
        //int clientOs = 0;
        if (clientOs == 0 && myDeviseYear < clientDeviceYear) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOs == 0 && myDeviseYear >= clientDeviceYear) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOs == 1 && myDeviseYear < clientDeviceYear) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else {
            System.out.println("Установите версию приложения для Android по ссылке.");
        }
        System.out.println("Задача № 3");
        int year = 1983;
        if (year < 1584) {
            System.out.println("Високосный год пока ещё не открыли.");
        } else if (year % 100 == 0 && year % 400 != 0) {
            System.out.println(year + " год - не является високосным.");

        } else if (year % 4 == 0) {
            System.out.println(year + " год - является високосным.");
        } else {
            System.out.println(year + " год - не является високосным.");
        }
        System.out.println("Задача №4");
        int deliveryDistance = 95;
        if (deliveryDistance < 20) {
            System.out.println("Срок доставки: 1 день.");
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            System.out.println("Срок доставки: 2 дня.");
        } else if (deliveryDistance >= 60 && deliveryDistance < 100) {
            System.out.println("Срок доставки: 3 дня.");
        } else {
            System.out.println("Доставки нет");
        }
        System.out.println("Задача №5");
        int monthNumber = 4;
        switch (monthNumber) {
            case 1:
            case 2:
            case 12:
                System.out.println("Месяц " + monthNumber + " Зима!");
                break;
            case 3:
            case 4:
            case 5:
                System.out.println("Месяц " + monthNumber + " Весна!");
                break;

            case 6:
            case 7:
            case 8:

                System.out.println("Месяц " + monthNumber + " Лето!");
                break;
            case 9:
            case 10:
            case 11:
                System.out.println("Месяц " + monthNumber + " Осень!");


            default:
        }
        System.out.println("Задача №6");

    }
}
