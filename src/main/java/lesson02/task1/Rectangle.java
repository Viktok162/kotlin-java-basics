package lesson02.task1; //Rectangle

import java.util.Scanner;

public class Rectangle {
    static void main() {
        Scanner scan = new Scanner(System.in);
        int side_1;
        int side_2;

        IO.println("\nПрограмма вычисления периметра и площади прямоугольника.");
        IO.print("Введите длину прямоугольника: ");
        side_1 = scan.nextInt();
        IO.print("Введите ширину прямоугольника: ");
        side_2 = scan.nextInt();
        IO.println("\nПериметр прямоугольника: " + (2 * side_1 + 2 * side_2));
        IO.println("Площадь прямоугольника: " + (side_1 * side_2));
        scan.close();
    }
}