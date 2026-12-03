package ru.mirea.task22.zadanie1;

// Калькулятор для выражений в обратной польской записи (ОПН)
public class RpnCalculator {
    private static final int STACK_SIZE = 100;

    public double calculate(String expression) throws CalculatorException {
        if (expression == null || expression.trim().isEmpty()) {
            throw new CalculatorException("Пустое выражение");
        }
        NumberStack stack = new NumberStack(STACK_SIZE);
        String[] tokens = expression.trim().split("\\s+");
        try {
            for (String token : tokens) {
                if (isOperator(token)) {
                    double b = stack.pop(); // правый операнд
                    double a = stack.pop(); // левый операнд
                    stack.push(apply(token, a, b));
                } else if (token.equals("sqrt")) {
                    double a = stack.pop(); // у корня один операнд
                    if (a < 0) {
                        throw new CalculatorException("Корень из отрицательного числа");
                    }
                    stack.push(Math.sqrt(a));
                } else if (token.matches("-?\\d+(\\.\\d+)?")) {
                    stack.push(Double.parseDouble(token));
                } else {
                    throw new CalculatorException("Неизвестный символ: " + token);
                }
            }
            double result = stack.pop();
            if (!stack.isEmpty()) {
                throw new CalculatorException("Лишние операнды: не хватает операций");
            }
            return result;
        } catch (IllegalStateException e) {
            // ошибки стека (пустой / переполненный) превращаем в ошибку калькулятора
            throw new CalculatorException(e.getMessage());
        }
    }

    private boolean isOperator(String token) {
        return token.length() == 1 && "+-*/^".contains(token);
    }

    private double apply(String op, double a, double b) throws CalculatorException {
        switch (op) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "^":
                return Math.pow(a, b);
            default: // "/"
                if (b == 0) {
                    throw new CalculatorException("Деление на ноль");
                }
                return a / b;
        }
    }

    // 5.0 -> "5", 3.5 -> "3.5"
    public static String format(double value) {
        if (value == Math.rint(value) && Math.abs(value) < 1e15) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}