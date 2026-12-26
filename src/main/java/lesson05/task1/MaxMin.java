package lesson05.task1;

import java.util.Arrays;
import java.util.Scanner;

public class maxMin {
    static void main() {

        Scanner scan = new Scanner(System.in);

        System.out.println("""
                
                Программа определения максимального и минимального
                элементов числового массива и их индексов.""");

        int n = 0;
        do{
            System.out.print("Введите размер массива: ");
            n = scan.nextInt();
            if (n < 1){
                System.out.println("Некорректный размер массива.");
            }
        } while (n < 1);

        int[] a = new int[n];
        System.out.print("Введите массив чисел: ");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }
        scan.close();

        System.out.print("\nЗадан массив: " + Arrays.toString(a));
        int max = a[0];
        int min = a[0];
        int iMax = 0;
        int iMin = 0;

        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
                iMax = i;
            }
            if (a[i] < min) {
                min = a[i];
                iMin = i;
            }
        }
        System.out.printf("\nМинимальный  элемент массива: %d, его индекс: %d.", min, iMin);
        System.out.printf("\nМаксимальный элемент массива: %d, его индекс: %d.\n", max, iMax);
    }
}
