package lesson05.task3;

import java.util.Arrays;
import java.util.Scanner;

public class Reverse {
    static void main() {

        Scanner scan = new Scanner(System.in);

        System.out.println("\nПрограмма разворота массива.");

        System.out.print("Введите размер массива: ");

        int n = scan.nextInt();
        int[] a = new int[n];
        int count = n/2;
        System.out.print("Введите массив чисел: ");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }
        System.out.println("\nЗадан массив: " + Arrays.toString(a));

        for (int i = 0; i < a.length/2; i++){

            int x = a[a.length-1-i];
            a[a.length-1-i] = a[i];
            a[i] = x;
        }

        System.out.println("Реверсивный массив: " + Arrays.toString(a));

        scan.close();

    }
}
