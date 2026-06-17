/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.mathoperations;

/**
 *
 * @author user
 */
import java.io.*;

public class MathProcessorApp {

    // Метод для зчитування рядка
    public static String readTextLine() throws IOException {
        BufferedReader readerObj = new BufferedReader(new InputStreamReader(System.in));
        return readerObj.readLine();
    }

    // Метод для зчитування дійсного числа
    public static float fetchDecimalValue() throws IOException {
        while (true) {
            try {
                String inputStr = readTextLine();
                return Float.parseFloat(inputStr);
            } catch (NumberFormatException errorException) {
                System.out.println("Помилка! Введіть дійсне число:");
            }
        }
    }

    // Метод для зчитування цілого числа
    public static int fetchIntegerValue() throws IOException {
        while (true) {
            try {
                String inputStr = readTextLine();
                return Integer.parseInt(inputStr);
            } catch (NumberFormatException errorException) {
                System.out.println("Помилка! Введіть ціле число:");
            }
        }
    }

    // Метод порівняння двох чисел
    public static void evaluateValues(float firstVal, float secondVal) {
        if (firstVal > secondVal)
            System.out.println(firstVal + " більше за " + secondVal);
        else if (firstVal < secondVal)
            System.out.println(firstVal + " менше за " + secondVal);
        else
            System.out.println("Числа рівні");
    }

    // Арифметичні методи
    public static float performAddition(float leftOperand, float rightOperand) {
        return leftOperand + rightOperand;
    }

    public static float performSubtraction(float leftOperand, float rightOperand) {
        return leftOperand - rightOperand;
    }

    public static float performMultiplication(float leftOperand, float rightOperand) {
        return leftOperand * rightOperand;
    }

    public static float performDivision(float leftOperand, float rightOperand) {
        if (rightOperand == 0) {
            System.out.println("Ділення на нуль неможливе!");
            return 0;
        }
        return leftOperand / rightOperand;
    }

    // Метод збільшення суми і різниці у циклі
    public static void executeCalculationCycle(int valX, int valY) {
        int totalSum = valX + valY;
        int diffResult = valX - valY;
        for (int step = 1; step <= 10; step++) {
            System.out.println("Ітерація " + step + ": сума = " + (totalSum * step * 10) + ", різниця = " + (diffResult * step * 5));
        }
    }

    public static void main(String[] programArgs) throws IOException {
        System.out.println("Введіть перше число:");
        float inputOne = fetchDecimalValue();

        System.out.println("Введіть друге число:");
        float inputTwo = fetchDecimalValue();

        System.out.println("\nПорівняння чисел:");
        evaluateValues(inputOne, inputTwo);

        System.out.println("\nСума = " + performAddition(inputOne, inputTwo));
        System.out.println("Різниця = " + performSubtraction(inputOne, inputTwo));
        System.out.println("Множення = " + performMultiplication(inputOne, inputTwo));
        System.out.println("Ділення = " + performDivision(inputOne, inputTwo));

        System.out.println("\nТестуємо цикл збільшення суми та різниці:");
        executeCalculationCycle((int) inputOne, (int) inputTwo);
    }
}