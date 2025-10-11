package ru.stepup.Main;

import ru.stepup.Arithmetic.Fraction;
import ru.stepup.Arithmetic.Sum;
import ru.stepup.MethodsByThemes.Theme8;
import ru.stepup.MethodsByThemes.Theme9;

import static ru.stepup.MethodsByThemes.Theme8.sumAll;


public class oldMain {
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

        // System.out.println("\n-------------------\nTheme  8. Razdel 2. Task 3.\n-------------------\n");
        // if (args.length < 2) {
        //    System.out.println("Peredayte parametry commandnoy stroki");
        //    return;
        // }
        //double result = powerFromStrings(args[0], args[1]);
        // System.out.println("Result: " + result);
        System.out.println("\n-------------------\nTheme  8. Razdel 2. Task 4.\n-------------------\n");
        Theme8.Theme8Part2Task4();

        System.out.println("\n-------------------\nTheme  9. Task 2.\n-------------------\n");
        Theme9.Theme9Task2();
        System.out.println("\n-------------------\nTheme  9. Task 3.\n-------------------\n");
        Theme9.Theme9Task3();
        System.out.println("\n-------------------\nTheme  9. Task 4.\n-------------------\n");
        Theme9.Theme9Task4();
        System.out.println("\n-------------------\nTheme  9. Part 2. Task 1.\n-------------------\n");
        Theme9.Theme9Sause();
        System.out.println("\n-------------------\nTheme  9. Part 3. Task 1.\n-------------------\n");
        String[] arguments = {"abcd", "10", "3qq4", "1"};
        Sum.sum(arguments);

    }
}

