package ru.stepup.MethodsByThemes;

import ru.stepup.ScoreList.Student;
import ru.stepup.Arithmetic.Fraction;

public class Theme7 {
    public static void Theme7_Task1() {
        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(2, 5);
        Fraction f3 = new Fraction(7, 8);

        Fraction result = f1.sum(f2).sum(f3).minus(5);

        System.out.println("Результат операции: " + result);
    }

    public static void Theme7_Task3() {
        Student s1 = new Student("Николай");
        s1.addGrade(5);
        s1.addGrade(5);
        s1.addGrade(5);

        Student s2 = new Student("Олег", new int[]{3, 2, 4});

        Student s3 = new Student("Руслан", new int[]{5, 4, 4});
        String name = s3.getName();

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s1.getGrades());
        System.out.println("Имя студента: " + name);

    }
}
