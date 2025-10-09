package ru.stepup.Main;

import ru.stepup.arithmetic.Fraction;

import static ru.stepup.MethodsByThemes.Theme8.sumAll;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n-------------------\nТема 6. Задание 1.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme6.Theme6_Task1();
        System.out.println("\n-------------------\nТема 6. Задание 2.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme6.Theme6_Task2();
        System.out.println("\n-------------------\nТема 6. Задание 3.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme6.Theme6_Task3();


        System.out.println("\n-------------------\nТема 7. Задание 1.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme7.Theme7_Task1();
        System.out.println("\n-------------------\nТема 7. Задание 3.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme7.Theme7_Task3();

        System.out.println("\n-------------------\nТема 8. Задание 1.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme8.Theme8_Task1();
        System.out.println("\n-------------------\nТема 8. Задание 2.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme8.Theme8_Task2();
        System.out.println("\n-------------------\nТема 8. Задание 3.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme8.Theme8_Task3();
        ru.stepup.MethodsByThemes.Theme8.printLengths();

        System.out.println("\n-------------------\nТема 8. Задание 5.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme8.Theme8_Task5();
        System.out.println("\n-------------------\nТема 8. Задание 6.\n-------------------\n");
        System.out.println("2 + 3/5 + 2.3 = " + sumAll(2, new Fraction(3, 5), 2.3));
        System.out.println("3.6 + 49/12 + 3 + 3/2 = " + sumAll(3.6, new Fraction(49, 12), 3, new Fraction(3, 2)));
        System.out.println("1/3 + 1 = " + sumAll(new Fraction(1, 3), 1));

        System.out.println("\n-------------------\nТема 8. Раздел 2. Задание 3.\n-------------------\n");
        ru.stepup.MethodsByThemes.Theme8.Theme8P2_Task3(new String []{"5","8"});
    }
}

