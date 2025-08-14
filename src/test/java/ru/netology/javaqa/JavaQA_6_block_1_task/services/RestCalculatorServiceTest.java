package ru.netology.javaqa.JavaQA_6_block_1_task.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RestCalculatorServiceTest {

    @Test
    public void testCalculateRestMonthsCase1() {
        RestCalculatorService service = new RestCalculatorService();

        int income = 10_000;
        int expenses = 3_000;
        int threshold = 20_000;

        int expected = 3;
        int actual = service.calculateRestMonths(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void testCalculateRestMonthsCase2() {
        RestCalculatorService service = new RestCalculatorService();

        int income = 100_000;
        int expenses = 60_000;
        int threshold = 150_000;

        int expected = 2;
        int actual = service.calculateRestMonths(income, expenses, threshold);

        Assertions.assertEquals(expected, actual);
    }
}
