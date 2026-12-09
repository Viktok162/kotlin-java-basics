package lesson04.task1;//

import java.util.Scanner;

public class Word_order {
    static void main() {
        String phrase;
        String word;
        StringBuilder subPhrase = new StringBuilder();
        StringBuilder newPhrase = new StringBuilder();
        int counter;
        int phraseLength;
        Scanner scan = new Scanner(System.in);

        IO.println("\nПрограмма для изменения порядка слов в заданной фразе.");
        IO.print("Введите фразу: ");
        phrase = scan.nextLine().strip();
        phraseLength = phrase.length();
        counter = phraseLength - phrase.replace(" ", "").length();

        if (counter < 1) {
            IO.println("Ошибка ввода.");
        } else {

            subPhrase.append(phrase);

            for (int i = counter; i > 0; i--) {//
                word = subPhrase.substring(subPhrase.lastIndexOf(" ") + 1);
                newPhrase.append(word).append(" ");
                subPhrase.delete(subPhrase.lastIndexOf(" "), phraseLength);
                phraseLength = subPhrase.length();
            }

            IO.println("Новая фраза: " + newPhrase.append(subPhrase));
        }
        scan.close();
    }
}