package lesson02.task2; //Student_score

import java.util.Scanner;

public class Student_score {
    static void main() {
        Scanner scan = new Scanner(System.in);
        int points;

        IO.println("\nПрограмма определения оценки студента по баллам.");
        IO.print("Введите количество баллов: ");
        points = scan.nextInt();

        if (points >= 90 && points <= 100) {
            IO.println("Оценка A");
        } else if (points >= 75 && points <= 89) {
            IO.println("Оценка B");
        } else if (points >= 50 && points <= 74) {
            IO.println("Оценка C");
        } else if (points >= 30 && points <= 49) {
            IO.println("Оценка D");
        } else if (points >= 0 && points <= 29) {
            IO.println("Оценка F");
        } else IO.println("Ошибка ввода баллов.");
        scan.close();
    }
}
