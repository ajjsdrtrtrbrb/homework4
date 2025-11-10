package org.homework4;

public class Calculator {
    public int division(int a, Integer b) {
        int localVar = 0;
        try {
            localVar = a / b;
        } catch (ArithmeticException e) {
            System.out.printf("Message from java: %s \n", e.getMessage());
            System.out.println("Арифметична помилка");
            return 88888;
        } catch (Exception e) {
            System.out.printf("Message from java: %s \n", e.getMessage());
            System.out.println("Сталася помилка");
            return 99999;
        }
        return localVar;
    }

    public double division(double a, Double b) {
        double localVar = 0;
        try {
            localVar = a / b;
        } catch (ArithmeticException e) { // формально не произойдёт при данных параметрах
            System.out.printf("Message from java: %s \n", e.getMessage());
            System.out.println("Арифметична помилка");
            return 88888;
        } catch (Exception e) {
            System.out.printf("Message from java: %s \n", e.getMessage());
            System.out.println("Сталася помилка");
            return 99999;
        }
        return localVar;
    }

    public int division(String num1, String num2) {
        int result = 0;
        try {
            int a1 = Integer.parseInt(num1);
            int a2 = Integer.parseInt(num2);
            result = a1 / a2;
        } catch (ArithmeticException e) {
            System.out.printf("Message from java: %s \n", e.getMessage());
            System.out.println("Арифметична помилка");
            return 88888;
        } catch (NumberFormatException numberFormatException) {
            throw new MyException("невалідний формат параметру");

        }
        return result;
    }
}
