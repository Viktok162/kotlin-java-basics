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
//        int quanti = 1;
//        int max = 1;
//        int iMax = 0;
        int minPro = 0;

        System.out.print("Введите массив чисел: ");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }

        System.out.println("\nЗадан массив: " + Arrays.toString(a));




        int min = a[0];      // определение минимального значения в массиве
        int min1;
        for (int i : a) {
            if (i < min) min = i;
        }

        int j = 0;          // заполнение начала массива b минимальным значением
        for (int i : a) {
            if (i == min) {
                b[j] = i;
                j++;
            }
        }
                        // определение значения следующего за минимальным
        for (int i = 0; i < a.length; i++) {
            if (a[i] > min)
                minPro = a[i];
            for (int k = 0; k < a.length - 1; k++) {
                if (a[k] > min && a[k] < minPro) minPro = a[k];
            }
        }
        min1 = minPro;

                        // дополнение массива b следующим значением

        for (int i : a) {
            if (i == min1) {
                b[j] = i;
                j++;
                if (j == a.length) break;
            }
        }
        min = min1;


        System.out.println("\nНовый массив: " + Arrays.toString(b));
        scan.close();
    }
}

//        for (int i = 0; i < a.length; i++) {
//            quanti =1;
//            x = a[i];
//            for (int j = i + 1; j < a.length; j++){
//                if(a[j] == x) quanti++;
//            }
//            b[i] = quanti;
//        }
//        System.out.println("\nНовый массив: " + Arrays.toString(b));

//        for (int i = 0; i < b.length; i++) {
//            if (b[i] > max) {
//                max = b[i];
//                iMax = i;
//            }
//        }
//        for (int i = 0; i < max; i++){
//            c[i] = a[iMax];
//        }


//

