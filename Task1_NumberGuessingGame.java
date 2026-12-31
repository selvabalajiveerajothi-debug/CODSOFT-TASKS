import java.util.Random;
import java.util.Scanner;

public class Task1_NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        String playAgain;

        do {
            int number = random.nextInt(100) + 1;
            int attempts = 7;
            boolean guessed = false;

            System.out.println("\n=== NUMBER GUESSING GAME ===");
            System.out.println("Guess a number between 1 and 100");

            while (attempts > 0) {
                System.out.print("Enter your guess: ");

                if (!sc.hasNextInt()) {
                    System.out.println("Enter a valid number!");
                    sc.next();
                    continue;
                }

                int guess = sc.nextInt();

                if (guess < 1 || guess > 100) {
                    System.out.println("Enter between 1 and 100.");
                    continue;
                }

                attempts--;

                if (guess == number) {
                    System.out.println("Correct! You won!");
                    int points = (attempts + 1) * 10;
                    totalScore += points;
                    System.out.println("Points: " + points);
                    guessed = true;
                    break;
                } else if (guess < number) {
                    System.out.println("Too Low!");
                } else {
                    System.out.println("Too High!");
                }

                System.out.println("Attempts left: " + attempts);
            }

            if (!guessed) {
                System.out.println("Game Over! Number was " + number);
            }

            System.out.println("Total Score: " + totalScore);
            System.out.print("Play again? (yes/no): ");
            playAgain = sc.next();

        } while (playAgain.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
        sc.close();
    }
}
