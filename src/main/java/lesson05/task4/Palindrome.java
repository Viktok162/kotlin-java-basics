package lesson05.task4;

import java.util.Arrays;
import java.util.Scanner;

public class Palindrome {
    static void main() {

        Scanner scan = new Scanner(System.in);


        System.out.println("\nПрограмма проверяет, читается ли массив одинаково с обеих сторон.");
        System.out.print("Введите размер массива: ");

        int n = scan.nextInt();
        int[] a = new int[n];
        System.out.print("Введите массив чисел: ");
        for (int i = 0; i < n; i++) {
            a[i] = scan.nextInt();
        }
        scan.close();

        System.out.println("\nЗадан массив: " + Arrays.toString(a));

        boolean isPalindrome = true;
        for (int i = 0; i < a.length / 2; i++) {
            if (a[i] != a[a.length - 1 - i]) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("Это массив-палиндром.");
        } else {
            System.out.println("Это обычный массив.");
        }
    }
}
