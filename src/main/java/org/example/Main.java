package org.example;

public class Main {
    public static void main(String[] args) {

        // 1. Входные данные
        int initialBalance = 100; //начальный счет клиента
        int topUpAmount = 1100; // сумма пополнения

        // 2. Переменные для результатов
        int bonus;
        int finalBalance;

        // 3. Условие начисления бонусов
        if (topUpAmount > 1000) {
            bonus = topUpAmount / 100; // 1 рубль за каждые 100 рублей пополнения
        } else {
            bonus = 0; // если пополнение 1000 рублей и меньше – бонусов нет
        }

        // 4. Считаем итоговый баланс
        finalBalance = initialBalance + topUpAmount + bonus;

        // 5. Выводим результаты на экран
        System.out.println("Итоговый счет: " + finalBalance + " руб.");
        System.out.println("Бонусные рубли: " + bonus + "руб.");
    }
}