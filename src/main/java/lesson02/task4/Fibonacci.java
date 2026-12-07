package lesson02.task4; //Fibonacci

import java.util.Scanner;

public class Fibonacci {
    static void main() {
        Scanner scan = new Scanner(System.in);

        IO.println("\nПрограмма вычисления числа Фибоначчи с номером N.");
        IO.print("Задайте число N (от 0 до 46): ");
        int numberF = scan.nextInt();

        if (numberF > 46 || numberF < 0) {
            IO.println("Ошибка ввода: диапазон корректных значений N от 0 до 46.");
        } else System.out.printf("Число Фибоначчи %d равно %d \n", numberF, fibo(numberF));

        scan.close();
    }

    static int fibo(int numF) {
        if (numF == 0)
            return 0;
        if (numF == 1)
            return 1;
        return fibo(numF - 2) + fibo(numF - 1);

    }
}
