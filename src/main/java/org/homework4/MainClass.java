package org.homework4;

import java.util.List;
import java.util.Map;

public class MainClass {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        System.out.println(calculator.division(5, 0));
        System.out.println(calculator.division(5, (Integer) null));//здесь нужно приведение к Integer, потому что если просто null поставить, джава не поймет какой коткретно метод division вызвать, потому что и там и там вторым параметром идет ссылка
        System.out.println(calculator.division(10, 5));//позитиный кейс
        System.out.println("-".repeat(10));
        System.out.println(calculator.division(5.0, 0.0));  // Infinity (валидно)
        System.out.println(calculator.division(5.0, null));
        System.out.println("-".repeat(10));
        System.out.println(calculator.division("10", "0"));
        try {
            System.out.println(calculator.division("10", "test"));
        } catch (MyException myException) {
            System.out.println(myException.getMessage());
        }
        System.out.println(calculator.division("10", "2"));
        System.out.println("work with array");
        double[] array = {12.2, 5.3, -3.0, 45.25, 0, 0.25, 10.4};
        WorkWithMassive workWithMassive = new WorkWithMassive();
        workWithMassive.analyzwMassive(array, 3.5);
        System.out.println("_".repeat(5));
        workWithMassive.analyzwMassive2(array, 1.2);
        System.out.println("work with array");
        Map<String, List<Double>> map = workWithMassive.analyzwMassiveAndGroupBy(array, 5.3);
        for (Map.Entry<String, List<Double>> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

    }
}
