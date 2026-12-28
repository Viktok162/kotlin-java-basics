package lesson06.task2;

import java.util.Arrays;

public class FrequencySorting {
    static void main() {

//        Тестовый режим
//        Scanner scan = new Scanner(System.in);
//
        System.out.println("\nПрограмма сортировки по частоте и по возрастанию \nэлементов массива положительных чисел.");
//        System.out.print("Введите размер массива: ");
//
//        int n = scan.nextInt();
        int[] a = {5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};
        // 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5
        // 4, 3, 2, 1, 6, 3, 1, 2, 3, 5, 7
        // 4, 9, 0, 7, 2, 5, 8, 1, 6, 3, 7
       // 1, 2, 3, 4, 5, 6, 7, 8, 1, 2, 9

        int[] b = new int[11];
        int[] c = new int[11];
        int[] f = new int[11];
        int ixSt = 0;
        int maxF;
        int minPro = 0;

//        Тестовый режим
//        System.out.print("Введите массив чисел: ");
//        for (int i = 0; i < n; i++) {
//            a[i] = scan.nextInt();
//        }
//        scan.close();

        System.out.println("\nЗаданый массив:  " + Arrays.toString(a));

        int max = a[0];         // определение максимального значения в массиве a
        for (int i : a) {
            if (i > max) {
                max = i;
            }
        }

        int min = a[0];      // определение минимального значения в массиве a
        int min1;
        for (int i : a) {
            if (i < min) min = i;
        }

        int j = 0;          // заполнение начала массива b минимальным значением
        for (int i : a) {
            if (i == min) {
                b[j] = i;
                if (j < a.length - 1) j++;  // FIX, определение границ массива
            }
        }

        // создание промежуточного массива b с сортировкой элементов по возрастанию
        do {
            // определение значения следующего за минимальным
            for (int i : a) {
                if (i > min)
                    minPro = i;
                for (int k = 0; k < a.length-1; k++) {    // FIX было: k < a.length-1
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
            }min = min1;
        } while (max > min);

        //System.out.println("Промежуточный массив: " + Arrays.toString(b));

        // создание массива F
        for (int i = 0; i < b.length; i++) {
            int fre = 1;
            for (int l = i + 1; l < b.length; l++) {
                if (b[i] == b[l]) fre++;
            }
            f[i] = fre;
        }

        // Базовый цикл создания итогового массива
        do {
            // определение наибольшего элемента в массиве F
            maxF = f[0];
            for (int i : f) {
                if (i > maxF) {
                    maxF = i;
                }
            }

            // формирование итогового массива с
            for (int i = 0; i < f.length; i++) {
                if (f[i] == maxF) {
                    int ixC;
                    for (ixC = 0; ixC < maxF; ixC++) {
                        c[ixC + ixSt] = b[i];
                    }
                    ixSt = ixSt + ixC;
                }
            }

            // крушение пирамид
            for (int i = 0; i < f.length; i++) {
                if (f[i] == maxF) {
                    for (int y = 0; y < maxF; y++) {
                        f[i + y] = 0;
                    }
                }
            }
        } while (maxF > 1);

        System.out.println("Итоговый массив: " + Arrays.toString(c));
    }
}