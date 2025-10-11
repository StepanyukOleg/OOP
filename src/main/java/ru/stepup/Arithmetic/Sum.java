package ru.stepup.Arithmetic;

public class Sum {
    public static void sum(String[] args) {
        double sum = 0;
        for (String arg : args) {
            if (isValidDouble(arg)) {
                sum += Double.parseDouble(arg);
            } else {
                System.out.println("Передано некорректное значение: " + arg);
            }
        }
        if (sum == (long) sum) {
            System.out.println("Результат:" + (long) sum);
        } else {
            System.out.println("Результат:" + sum);
        }
    }

    private static boolean isValidDouble(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        String doubleRegex = "^[+-]?((\\d+\\.?\\d*)|(\\.\\d+))([eE][+-]?\\d+)?$";
        return s.matches(doubleRegex);
    }
}
