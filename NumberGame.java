import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    private static final int MIN = 1;
    private static final int MAX = 100;
    private static final int MAX_ATTEMPTS = 10;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int roundsWon = 0;
        int roundsPlayed = 0;

        System.out.println("=== NUMBER GAME ===");
        System.out.println("Guess a number between " + MIN + " and " + MAX);

        boolean playAgain;

        do {
            roundsPlayed++;
            boolean roundResult = playSingleRound(scanner);
            if (roundResult) {
                roundsWon++;
            }

            System.out.print("Do you want to play another round? (y/n): ");
            playAgain = scanner.next().trim().equalsIgnoreCase("y");

        } while (playAgain);

        System.out.println("Game Over!");
        System.out.println("Rounds played: " + roundsPlayed);
        System.out.println("Rounds won: " + roundsWon);
        System.out.println("Score: " + (roundsWon * 10));
        scanner.close();
    }

    private static boolean playSingleRound(Scanner scanner) {
        Random random = new Random();
        int secretNumber = random.nextInt(MAX - MIN + 1) + MIN;
        int attemptsUsed = 0;

        while (attemptsUsed < MAX_ATTEMPTS) {
            System.out.print("Enter your guess (" + (MAX_ATTEMPTS - attemptsUsed) + " attempts left): ");
            int guess;

            // basic input validation
            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid integer.");
                scanner.next();
                continue;
            }

            guess = scanner.nextInt();
            attemptsUsed++;

            if (guess < MIN || guess > MAX) {
                System.out.println("Your guess is out of range. It must be between " + MIN + " and " + MAX + ".");
                continue;
            }

            if (guess == secretNumber) {
                System.out.println("Correct! You guessed the number in " + attemptsUsed + " attempts.");
                return true;
            } else if (guess < secretNumber) {
                System.out.println("Too low.");
            } else {
                System.out.println("Too high.");
            }
        }

        System.out.println("You have used all attempts. The number was: " + secretNumber);
        return false;
    }
}