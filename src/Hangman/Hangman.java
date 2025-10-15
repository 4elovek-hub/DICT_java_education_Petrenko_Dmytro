package Hangman;
import java.util.Scanner;
import java.util.Random;

public class Hangman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("HANGMAN");

        String[] words = {"python", "java", "javascript", "kotlin"};
        String secretWord = words[random.nextInt(words.length)];

        char[] guessedWord = new char[secretWord.length()];
        for (int i = 0; i < guessedWord.length; i++) {
            guessedWord[i] = '-';
        }

        int attempts = 8;
        while (attempts > 0) {
            System.out.println(guessedWord);
            System.out.print("Input a letter: > ");
            String input = scanner.nextLine();


            if (input.isEmpty()) continue;

            char letter = input.charAt(0);

            boolean found = false;
            for (int i = 0; i < secretWord.length(); i++) {
                if (secretWord.charAt(i) == letter) {
                    guessedWord[i] = letter;
                    found = true;
                }
            }

            if (!found) {
                System.out.println("That letter doesn't appear in the word");
            }

            attempts--;

            if (String.valueOf(guessedWord).equals(secretWord)) {
                System.out.println(guessedWord);
            }
        }

        System.out.println("Thanks for playing!");
        System.out.println("We'll see how well you did in the next stage");

        scanner.close();
    }
}