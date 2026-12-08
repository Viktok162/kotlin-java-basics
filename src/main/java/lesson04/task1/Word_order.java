package lesson04.task1;

import java.util.Scanner;

public class Word_order {
    static void main() {
        String phrase;
        String word;
        StringBuilder newPhrase = new StringBuilder();
        int counter = 0;
        int phraseLength;
        Scanner scan = new Scanner(System.in);

        IO.println("\nПрограмма для изменения порядка слов в заданной фразе.");
        IO.print("Введите фразу: ");
        phrase = scan.nextLine();
        phraseLength = phrase.length();
        //if(phraseLength > 1) {
            counter = phrase.lastIndexOf(" ");
            newPhrase =phrase.substring(counter + 1, phraseLength);





        //} else IO.print("Ошибка ввода.");




        scan.close();
    }
}