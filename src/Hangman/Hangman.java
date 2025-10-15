package Hangman;
import java.util.Scanner;
import java.util.Random;
import java.util.*;

public class Hangman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("HANGMAN");

        String[] words = {"python", "java", "javascript", "kotlin"};
        String secretWord = words[random.nextInt(words.length)];

        char[] guessedWord = new char[secretWord.length()];
        Arrays.fill(guessedWord, '-');


        Set<Character> usedLetters = new HashSet<>();

        int lives = 8;

        while (lives > 0) {
            System.out.println(guessedWord);
            System.out.print("Input a letter: > ");
            String input = scanner.nextLine();

            if (input.length() != 1) {
                System.out.println("You should input a single letter");
                continue;
            }

            char letter = input.charAt(0);

            if (!(letter >= 'a' && letter <= 'z')) {
                System.out.println("Please enter a lowercase English letter");
                continue;
            }

            if (usedLetters.contains(letter)) {
                System.out.println("You've already guessed this letter");
                continue;
            }

            usedLetters.add(letter);

            if (secretWord.indexOf(letter) != -1) {
                boolean improved = false;

                for (int i = 0; i < secretWord.length(); i++) {
                    if (secretWord.charAt(i) == letter && guessedWord[i] == '-') {
                        guessedWord[i] = letter;
                        improved = true;
                    }
                }

                if (!improved) {
                    System.out.println("No improvements");
                    lives--;
                }

            } else {
                System.out.println("That letter doesn't appear in the word");
                lives--;
            }

            if (String.valueOf(guessedWord).equals(secretWord)) {
                System.out.println("You guessed the word " + secretWord + "!");
                System.out.println("You survived!");
                return;
            }
        }

        System.out.println("You lost!");
        scanner.close();
    }
}