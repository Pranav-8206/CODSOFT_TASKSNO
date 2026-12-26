
import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        String playAgain;

        System.out.println("================================");
        System.out.println("       WELCOME TO NUMBER GAME");
        System.out.println("================================");

        do {

            int randomNumber = random.nextInt(100) + 1;
            int attempts = 0;
            int maxAttempts = 7;
            boolean won = false;

            System.out.println("\nGuess the number between 1 and 100");
            System.out.println("You have 7 attempts.");

            while (attempts < maxAttempts) {

                System.out.print("\nEnter your guess: ");

                int guess;

                try {
                    guess = Integer.parseInt(sc.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Enter a number.");
                    continue;
                }

                if (guess < 1 || guess > 100) {
                    System.out.println("Please enter 1 to 100.");
                    continue;
                }

                attempts++;

                if (guess == randomNumber) {

                    System.out.println("Congratulations! You Won!");
                    System.out.println("Attempts: " + attempts);

                    won = true;
                    score++;
                    break;

                } else if (guess < randomNumber) {

                    System.out.println("Too Low! Try Again.");

                } else {

                    System.out.println("Too High! Try Again.");
                }

                System.out.println("Remaining Attempts: "
                        + (maxAttempts - attempts));
            }

            if (!won) {
                System.out.println("\nGame Over!");
                System.out.println("Correct Number: " + randomNumber);
            }

            System.out.print("\nPlay Again? (yes/no): ");
            playAgain = sc.nextLine().trim();

        } while (playAgain.equalsIgnoreCase("yes")
                || playAgain.equalsIgnoreCase("y"));

        System.out.println("\n================================");
        System.out.println("             SCORE");
        System.out.println("================================");
        System.out.println("Rounds Won: " + score);
        System.out.println("Thank You For Playing!");

        sc.close();
    }
}
