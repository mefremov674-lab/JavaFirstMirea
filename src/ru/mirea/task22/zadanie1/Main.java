package ru.mirea.task22.zadanie1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RpnCalculator calculator = new RpnCalculator();
        System.out.println("RPN-калькулятор. Операции: + - * / ^ sqrt");
        System.out.println("Пример: 2 3 * 4 5 * +");
        while (true) {
            System.out.print("Введите выражение (exit - выход): ");
            String line = sc.nextLine();
            if (line.trim().equalsIgnoreCase("exit")) {
                break;
            }
            try {
                System.out.println("Результат: " + RpnCalculator.format(calculator.calculate(line)));
            } catch (CalculatorException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }
}