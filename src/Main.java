//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Задание №1");
        int clientOs = 0;
        switch (clientOs) {
            case 0:
                System.out.println("Установите версию приложения для iOS по ссылке.");
                break;
            case 1:
                System.out.println("Установите версию приложения для Android по ссылке.");
                break;
            default:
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
        int year = 1800;
        if (year % 4 == 0) {
            if (year % 100 == 0 && year % 400 != 0) {
                System.out.println(year + " год - не является високосным.");
            } else {
                System.out.println(year + " год - является високосным.");
            }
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
        int monthNumber = 12;
        switch (monthNumber) {
            case 1:
                System.out.println("Январь. Зима!");
                break;
            case 2:
                System.out.println("Февраль. Зима!");
                break;
            case 3:
                System.out.println("Марток одевай семь порток. Весна!");
                break;
            case 4:
                System.out.println("Апрель. Весна же!");
                break;
            case 5:
                System.out.println("Май. Все на шашлыки. Весна!");
                break;
            case 6:
                System.out.println("Июнь. У нас время мошки. Если не знаете что это такое, милости просим))");
                System.out.println("Лето!");
                break;
            case 7:
                System.out.println("Июль. Лето!");
                break;
            case 8:
                System.out.println("Август. Лето!");
                break;
            case 9:
                System.out.println("Сентябрь. Осень!");
                break;
            case 10:
                System.out.println("Октябрь. Осень!");
                break;
            case 11:
                System.out.println("Ноябрь. Чорная пятница. Осень!");
                break;
            case 12:
                System.out.println("Декабрь. Зима!");
                break;
            default:
        }
        System.out.println("Задача №6");

    }
}
