package lesson04.task2;
import java.util.Scanner;


public class Code_ASCII {
    static void main() {
        Scanner scan = new Scanner(System.in);
        String phrase;
        int counter;
        int code;

        IO.println("\nПреобразование символов в код ASCII.");
        IO.print("Введите символ или фразу: ");
        phrase = scan.nextLine().strip();
        counter = phrase.length();
        IO.print("код ASCII: ");

        for (int i = 0; i < counter; i++ ){
            char let = phrase.charAt(i);
            IO.print((int)let + " ");
        }
        IO.println("");

        IO.println("\nПреобразование кода ASCII в символы.");
        IO.print("Введите коды ASCII (0 - exit): ");
        while (true) {
            code = scan.nextInt();
            IO.print((char)code);

            if (code == 0) break;
        }
        IO.println("");
        scan.close();
    }
}
