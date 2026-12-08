package lesson04.task1;

import java.util.Scanner;

public class Word_order {
    static void main() {
        String phrase;
        String word;
        StringBuilder subPhrase = new StringBuilder();
        StringBuilder newPhrase = new StringBuilder();
        int counter1;
        int counter2;
        int phraseLength;
        Scanner scan = new Scanner(System.in);

        IO.println("\nПрограмма для изменения порядка слов в заданной фразе.");
        IO.print("Введите фразу: ");
        phrase = scan.nextLine().strip();
        phraseLength = phrase.length();
        subPhrase.append(phrase);
        counter1 = subPhrase.indexOf(" ");
        counter2 = subPhrase.lastIndexOf(" ");

        while (counter2 >= counter1) {

            counter2 = subPhrase.lastIndexOf(" ");
            IO.println("счетчик: " + counter2);
            word = subPhrase.substring(counter2 + 1, phraseLength);
            newPhrase.append(word).append(" ");
            subPhrase.delete(counter2, phraseLength);
            phraseLength = subPhrase.length();
        }//} while (counter > 1);

//        counter = subPhrase.lastIndexOf(" ");
//        IO.println("счетчик: " + counter);
//        word = subPhrase.substring(counter + 1, phraseLength);
//        newPhrase.append(word).append(" ");
//        subPhrase.delete(counter, phraseLength);
//        phraseLength = subPhrase.length();

        IO.println("Новая фраза: " + newPhrase);



        //} else IO.print("Ошибка ввода.");

        scan.close();
    }
}