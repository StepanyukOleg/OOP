package ru.stepup.Arithmetic;

public class Sum {
    public static void sum(String[] args) {
        double sum = 0;
        for (String arg : args) {
            try {
                sum += Double.parseDouble(arg);
            } catch (NumberFormatException e) {
                System.out.println("Передано некорректное значение.");
            }
        }
        if (sum == (long) sum) {
            System.out.println((long) sum);
        } else {
            System.out.println(sum);
        }
    }
}
