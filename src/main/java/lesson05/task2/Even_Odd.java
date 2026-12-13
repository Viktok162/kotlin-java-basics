package lesson05.task2;

import java.util.Arrays;
import java.util.Scanner;

public class Even_Odd {
    static void main() {

        int even = 0;
        int odd = 0;
        Scanner scan = new Scanner(System.in);

        System.out.println("""
                
                Программа определения количества
                четных и нечетных чисел в массиве.""");

        System.out.print("Введите размер массива: ");
        int n = scan.nextInt();
        int[] a = new int[n];

        System.out.print("Введите массив чисел: ");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }
        System.out.print("\nЗадан массив: " + Arrays.toString(a));

        for (int x : a) {
            if (x % 2 == 0) even++;
            else odd++;
        }

        System.out.printf("\nВ заданном массиве четных чисел: %d, нечетных: %d.\n", even, odd);

        scan.close();
    }
}