package lesson06.task2;

import java.util.Arrays;
import java.util.Scanner;

public class Frequency_sorting {
    static void main() {

        Scanner scan = new Scanner(System.in);

        System.out.println("\nПрограмма переставляет в массиве отрицательные числа вперёд.");
        System.out.print("Введите размер массива: ");

        int n = scan.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        int[] c = new int[n];
        int quanti = 1;
        int max = 1;
        int iMax = 0;
        //int j = 0;
        int x = 0;

        System.out.print("Введите массив чисел: ");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        System.out.println("\nЗадан массив: " + Arrays.toString(a));


        for (int i = 0; i < a.length; i++) {
            quanti =1;
            x = a[i];
            for (int j = i + 1; j < a.length; j++){
                if(a[j] == x) quanti++;
            }
            b[i] = quanti;
        }
        System.out.println("\nНовый массив: " + Arrays.toString(b));

        for (int i = 0; i < b.length; i++) {
            if (b[i] > max) {
                max = b[i];
                iMax = i;
            }
        }
        for (int i = 0; i < max; i++){
            c[i] = a[iMax];
        }



        scan.close();
    }
}
