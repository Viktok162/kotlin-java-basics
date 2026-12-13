package lesson05.task1;

import java.util.Arrays;
import java.util.Scanner;

public class Max_Min {
    static void main() {

        int iMax = 0;
        int iMin = 0;
        Scanner scan = new Scanner(System.in);

        System.out.println("""
                
                Программа определения максимального и минимального
                элементов числового массива и их индексов.""");
        System.out.print("Введите размер массива: ");
        int n = scan.nextInt();
        int[] a = new int[n];
        System.out.print("Введите массив чисел: ");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        System.out.print("\nЗадан массив: " + Arrays.toString(a));
        int max = a[0];
        int min = a[0];

        for (int i = 0; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
                iMax = i;
            }
            if (a[i] < min) {
                min = a[i];
                iMin = i;
            }
        }
        System.out.printf("\nМаксимальный элемент массива: %d, его индекс: %d.", max, iMax);
        System.out.printf("\nМинимальный  элемент массива: %d, его индекс: %d.\n", min, iMin);

        scan.close();
    }
}
