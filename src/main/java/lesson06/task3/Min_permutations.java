package lesson06.task3;

import java.util.Arrays;
import java.util.Scanner;

public class Min_permutations {
    static void main() {

        int[] a = {4,3,2,1};   // заданный массив {6,9,5,3,4,0,7,1,2,8};
        int indMin = 0;         // индекс минимального элемента массива
        int n = 0;              // счетчик1
        int q = 0;              // счетчик2
        int x;                  // буфер

        System.out.println("\nПрограмма определения количества минимальных перестановок " +
                "\nпри сортировке по возрастанию в массиве: " + Arrays.toString(a));

        // определение минимального значения в массиве
        for (int j = 0; j < a.length; j++) {
            int min = a[j];
            indMin = j;
            for (int i = j; i < a.length; i++) {
                if (a[i] < min) {
                    indMin = i;
                    min = a[i];
                }
            }

            //перестановка минимального элемента в начало массива
            if (indMin > (n + q)) {
                x = a[n + q];
                a[n + q] = a[indMin];
                a[indMin] = x;
                n++;
            } else q++;
        }
        System.out.println("\nИтоговый массив: " + Arrays.toString(a) + ", количество перестановок: " + n);
    }
}

