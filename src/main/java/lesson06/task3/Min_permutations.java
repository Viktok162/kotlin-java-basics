package lesson06.task3;

import java.util.Arrays;
import java.util.Scanner;

public class Min_permutations {
    static void main() {

        int[] a = {4,3,2,1};    // заданный массив {4,3,2,1,5,6,9,7,8};
        int indMin = 0;         // индекс минимального элемента массива
        int n = 0;              // счетчик
        int x;                  // буфер



        System.out.println("\nПрограмма определения количества минимальных перестановок " +
                "\nпри сортировке по возрастанию в массиве: " + Arrays.toString(a));

        // определение минимального значения в массиве
        for (int j = 0; j < a.length; j++) {
            for (int i = j; i < a.length; i++) {
                if (a[i] < a[j]) {
                    indMin = i;
                }
            }

            //перестановка минимального элемента в начало массива
            if (indMin > n) {
                x = a[n];
                a[n] = a[indMin];
                a[indMin] = x;
                n++;
            }
            //else n++;
        }
        System.out.println("\nИтоговый массив: " + Arrays.toString(a) + ", количество перестановок: " + n);







    }
}

