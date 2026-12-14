package lesson06.task1;

import java.util.Arrays;
import java.util.Scanner;

public class Negative_forward {
    static void main() {

        Scanner scan = new Scanner(System.in);

        System.out.println("\nПрограмма переставляет в массиве отрицательные числа вперёд.");
        System.out.print("Введите размер массива: ");

        int n = scan.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        int j = 0;

        System.out.print("Введите массив чисел: ");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        System.out.println("\nЗадан массив: " + Arrays.toString(a));

        for (int i = 0; i < a.length; i++) {
            if (a[i] < 0) {
                b[j] = a[i]; j++;
            }
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] > 0) {
                b[j] = a[i]; j++;
            }
        }

        System.out.println("\nНовый массив: " + Arrays.toString(b));

        scan.close();
    }
}
