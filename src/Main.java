//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // Task 1
        System.out.println();
        System.out.println("-- Task1 --");

        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        // Task 2
        System.out.println();
        System.out.println("-- Task2 --");

        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        // Task 3
        System.out.println();
        System.out.println("-- Task3 --");

        for (int i = 0; i <= 17; i += 2) {
            System.out.println(i);
        }

        // Task 4
        System.out.println();
        System.out.println("-- Task4 --");

        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }

        // Task 5
        System.out.println();
        System.out.println("-- Task5 --");

        for (int i = 1904; i <= 2096; i += 4) {
            System.out.println(i + " год является високосным");
        }

        // Task 6
        System.out.println();
        System.out.println("-- Task6 --");

        for (int i = 7; i <= 98; i += 7) {
            System.out.println(i);
        }

        // Task 7
        System.out.println();
        System.out.println("-- Task7 --");

        int powI = 1;
        for (int i = 1; i <= 10; i++) {
            System.out.println(powI);
            powI = powI * 2;
        }

        // Task 8
        System.out.println();
        System.out.println("-- Task8 --");

        int savings = 29000;
        int savingsAll = 0;

        for (int i = 1; i <= 12; i++) {
            savingsAll = savingsAll + savings;
            System.out.println("Месяц " + i + ". сумма накоплений равна " + savingsAll + " рублей");
        }

        // Task 9
        System.out.println();
        System.out.println("-- Task9 --");

        int savings2 = 29000;
        int savingsAll2 = 0;

        for (int i = 1; i <= 12; i++) {
            savingsAll2 = savingsAll2 + savingsAll2 / 100;
            savingsAll2 = savingsAll2 + savings2;
            System.out.println("Месяц " + i + ". сумма накоплений равна " + savingsAll2 + " рублей");
        }

        // Task 10
        System.out.println();
        System.out.println("-- Task10 --");

        int res;

        for (int i = 1; i <= 10; i++) {
            res = 2 * i;
            System.out.println("2 * " + i + " = " + res);
        }


    }
}