package lesson02.task4; //Fibonacci

import java.util.Scanner;

public class Fibonacci {
    static void main() {
        Scanner scan = new Scanner(System.in);

        int number1 = 0;
        int number2 = 1;
        int sumF = 0;

        IO.println("\nПрограмма вычисления числа Фибоначчи с номером N.");
        IO.print("Задайте число N (от 0 до 46): ");
        int numberF = scan.nextInt();

        if (numberF == 0) {
            sumF = 0;
        } else if (numberF == 1) {
            sumF = 1;
        } else if (numberF > 1 && numberF < 47) {
            for (int i = 1; i < numberF; i++) {
                sumF = number1 + number2;
                number1 = number2;
                number2 = sumF;
            }
        }

        if (numberF > 46 || numberF < 0)
            IO.println("Ошибка ввода: диапазон корректных значений N от 0 до 46.");
        else System.out.printf("Число Фибоначчи %d равно %d \n", numberF, sumF);

        scan.close();
    }
}
