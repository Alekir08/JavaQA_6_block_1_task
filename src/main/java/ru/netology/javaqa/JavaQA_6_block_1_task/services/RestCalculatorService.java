package ru.netology.javaqa.JavaQA_6_block_1_task.services;

public class RestCalculatorService {
    public int calculateRestMonths(int income, int expenses, int threshold) {
        int money = 0; // начальное количество денег
        int restMonths = 0; // счетчик месяцев отдыха

        for (int month = 1; month <= 12; month++) {
            if (money >= threshold) {
                // отдых
                money -= expenses;
                money /= 3;
                restMonths++;
            } else {
                // работа
                money += income;
                money -= expenses;
            }
        }

        return restMonths;
    }
}
