package Chatbot;
import java.util.Scanner;
public class Chatbot {
    public static void main(String[] args) {
        String botName = "Mona";
        int birthYear = 2025;

        System.out.println("Hello! My name is " + botName + ".");
        System.out.println("I was created in " + birthYear + ".");
        System.out.println("Please, remind me your name.");

        Scanner scanner = new Scanner(System.in);
        String yourName = scanner.nextLine();

        System.out.println("What a great name you have, " + yourName + "!");
        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");

        int remainder3 = scanner.nextInt();
        int remainder5 = scanner.nextInt();
        int remainder7 = scanner.nextInt();

        int yourAge = (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105;

        System.out.println("Your age is " + yourAge + "; that's a good time to start programming!");
        System.out.println("Now I will prove to you that I can count to any number you want!");

        int userInp = scanner.nextInt();
        for (int i = 0; i <= userInp; i++) {
            System.out.println(i + "!");
        }

        System.out.println("Let's test your programming knowledge.");
        System.out.println("Which of the following is a valid way to declare a variable in Java?");
        System.out.println("1. var name = 'John';");
        System.out.println("2. string name = \"John\";");
        System.out.println("3. String name = \"John\";");
        System.out.println("4. name := 'John';");

        int answer;
        do {
            answer = scanner.nextInt();
            if (answer != 3) {
                System.out.println("Please, try again.");
            }
        } while (answer != 3);

        System.out.println("Congratulations, you are right!");
        System.out.println("Goodbye, have a nice day!");
    }
}