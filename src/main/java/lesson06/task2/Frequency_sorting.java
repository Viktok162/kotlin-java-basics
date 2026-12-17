package lesson06.task2;

import java.util.Arrays;
import java.util.Scanner;

public class Frequency_sorting {
    static void main() {

//        Тестовый режим
//        Scanner scan = new Scanner(System.in);
//
//        System.out.println("\nПрограмма переставляет в массиве отрицательные числа вперёд.");
//        System.out.print("Введите размер массива: ");
//
//        int n = scan.nextInt();
        int[] a = {5, 3, 2, 1, 6, 3, 2, 1, 2, 3, 4};
        int[] b = new int[11];
        int[] c = new int[11];
        int minPro = 0;
        int indC = 0;
//        Тестовый режим
//        System.out.print("Введите массив чисел: ");
//        for (int i = 0; i < n; i++) {
//            a[i] = scan.nextInt();
//        }
//        scan.close();

        System.out.println("\nЗадан массив: " + Arrays.toString(a));

        int max = a[0];         // определение максимального значения в массиве
        for (int i : a) {
            if (i > max) {
                max = i;
            }
        }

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

        // создание промежуточного массива b с сортировкой элементов по возрастанию
        do {
            // определение значения следующего за минимальным
            for (int i : a) {
                if (i > min)
                    minPro = i;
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
        } while (max > min);

        System.out.println("Новый массив: " + Arrays.toString(b));

        // перемещение первого наиболее часто встречающегося элемента в начало массива C

        int freMax = 0;
        int fre = 0;
        int indB = 0;

        for (int i = 0; i < b.length; i++) {
            fre = 1;
            for (int l = i + 1; l < b.length; l++) {
                if (b[i] == b[l]) fre++;
            }
            if (freMax < fre) {
                freMax = fre;
                indB = i;
            }
        }
        System.out.println("Частота: " + freMax + ", индекс: " + indB);

        // запись первого элемента в массив С
        for (int i = 0; i < freMax; i++) {
            c[i] = b[indB];
            indC = i;
        }
        System.out.println("Массив-1 с: " + Arrays.toString(c));

        // определение второго и следующего элементов с той же частотой
        for (int i = indB + freMax; i < b.length; i++) {
            fre = 1;
            for (int l = i + 1; l < b.length; l++) {
                if (b[i] == b[l]) fre++;
            }
            // запись второго и следующего элементов с той же частотой в массив С
            if (fre == freMax) {
                indC = indC + 1;
                indB = i;
                for (int k = indC; k < indC + freMax; k++) {
                    c[k] = b[indB];
                }
                indC = indC + freMax;
            }
        }
        System.out.println("Массив-2 с: " + Arrays.toString(c));

        // определение элемента с меньшей частотой
        freMax = freMax - 1;

        for (int i = 0; i < b.length; i++) {
            fre = 1;
            for (int l = i + 1; l < b.length; l++) {
                if (b[i] == b[l]) fre++;
                if (fre == freMax + 1) i = i + freMax;
            }
            // дописываем элемент с меньшей частотой в массив С
            if (fre == freMax) {

                indB = i;
                for (int k = indC; k < indC + freMax; k++) {
                    c[k] = b[indB];
                }
                indC = indC + freMax;

            }
        }
        // дописываем элемент с меньшей частотой в массив С
        System.out.println("Массив-3 с: " + Arrays.toString(c));

        // определение элемента с минимальной частотой
        freMax = freMax - 1;

        for (int i = 0; i < b.length; i++) {
            fre = 1;
            for (int l = i + 1; l < b.length; l++) {
                if (b[i] == b[l]) fre++;
                if (fre > freMax) break;
            }
            // дописываем элемент с меньшей частотой в массив С
            if (fre == freMax) {

                indB = i;
                for (int k = indC; k < indC + freMax; k++) {
                    c[k] = b[indB];
                }
                indC = indC + freMax;

            }
        }
        // дописываем элемент с меньшей частотой в массив С
        System.out.println("Массив-4 с: " + Arrays.toString(c));
        }
    }

