package Hangman;
import java.util.Scanner;
import java.util.Random;
import java.util.*;


public class Hangman {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("HANGMAN");
        String choice;

        while (true) {
            System.out.print("Type \"play\" to play the game, \"exit\" to quit: > ");
            choice = scanner.nextLine();

            if (choice.equals("play")) {
                playGame(scanner);
            } else if (choice.equals("exit")) {
                break;
            }
        }

        scanner.close();
    }

    private static void playGame(Scanner scanner) {
        String[] words = {"python", "java", "kotlin", "javascript"};
        Random random = new Random();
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
                System.out.println(guessedWord);
                System.out.println("You guessed the word " + secretWord + "!");
                System.out.println("You survived!");
                return;
            }
        }

        System.out.println("You lost!");
    }
}
