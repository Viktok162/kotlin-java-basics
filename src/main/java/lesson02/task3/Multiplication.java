package lesson02.task3; //Multiplication

import java.util.Scanner;

public class Multiplication {
    static void main() {
        try (Scanner scan = new Scanner(System.in)) {
            int number;

            IO.println("Программа вывода таблицы умножения заданного числа.");
            IO.print("Задайте число: ");
            number = scan.nextInt();

            for (int i = 1; i <= 10; i++) {
                IO.println(number + " * " + i + " = " + i * number);
                // IO.println("%d * %d = %d".formatted(number, i, i * number));
            }
        }
    }
}
