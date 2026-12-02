import java.util.Scanner;
import java.util.Random;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int choiceDifficulty;
        int guess;
        int attempts = 0;
        int randomNumber = random.nextInt(100) + 1;


        System.out.println("Welcome to the Number Guessing Game!\n" +
                "I'm thinking of a number between 1 and 100.\n" +
                "You have 5 chances to guess the correct number.\n");

        System.out.println("Please select the difficulty level:\n" +
                "1. Easy (10 chances)\n" +
                "2. Medium (5 chances)\n" +
                "3. Hard (2 chances)\n");


        do {
            System.out.println("Enter you choice: ");
            choiceDifficulty = scanner.nextInt();

            if (choiceDifficulty == 1) {
                System.out.println("Great! You have selected the Easy difficulty level.\n" +
                        "Let's start the game!");
            } else if (choiceDifficulty == 2) {
                System.out.println("Great! You have selected the Medium difficulty level.\n" +
                        "Let's start the game!");
            } else if (choiceDifficulty == 3) {
                System.out.println("Great! You have selected the Hard difficulty level.\n" +
                        "Let's start the game!");
            } else {
                System.out.println("You entered an invalid number. Try Again !");
            }
        } while (choiceDifficulty < 1 || choiceDifficulty > 3);

        int maxAttempts;

        if (choiceDifficulty == 1) {
            maxAttempts = 10;
            System.out.println("You have 10 attempts !");
        } else if (choiceDifficulty == 2) {
            maxAttempts = 5;
            System.out.println("You have 5 attempts !");
        } else {
            maxAttempts = 2;
            System.out.println("You have 2 attempts !");
        }


        do  {

            System.out.println("Enter your guess: ");
            guess = scanner.nextInt();
            attempts++;

            if (guess > randomNumber) {
                System.out.println("Incorrect! The number is less than " + guess);
            } else if (guess < randomNumber) {
                System.out.println("Incorrect! The number is greater than " + guess);
            } else {
                System.out.println("Congratulations! You guessed the correct number.");
            }
        }while (guess != randomNumber && attempts < maxAttempts);

        scanner.close();

    }
}