package lesson06.task3;

import java.util.Arrays;
import java.util.Scanner;

public class Min_permutations {
    static void main() {

        int[] a = {4,3,2,1};
        int min;
        int indMinmin;

        System.out.println("\nПрограмма определения минимальных перестановок.");

        int min = a[0];      // определение минимального значения в массиве a

        for (int i = 0; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i];
                indMin = i;
            }
        }



    }
}

