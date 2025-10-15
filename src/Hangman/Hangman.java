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

        String hint = secretWord.substring(0, 2);
        for (int i = 2; i < secretWord.length(); i++) {
            hint += "-";
        }

        System.out.print("Guess the word " + hint + ": > ");
        String userGuess = scanner.nextLine();

        if (userGuess.equalsIgnoreCase(secretWord)) {
            System.out.println("You survived!");
        } else {
            System.out.println("You lost!");
        }

        scanner.close();
    }
}