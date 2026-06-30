import java.util.Random;
import java.util.Scanner;

public class MathQuiz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        char playAgain;

        System.out.println("Welcome to HW Math Test:");
        System.out.println("************************");

        do {
            int correctAnswers = 0;
            int totalRounds = 5;

            for (int i = 1; i <= totalRounds; i++) {
                // Generate a random number between 0 and 100
                int number = random.nextInt(101); // 101 makes it inclusive of 100

                // Determine if the number is even or odd
                boolean isEven = (number % 2 == 0);
                String typeString = isEven ? "Even" : "Odd";

                // Prompt the user
                System.out.print("What is " + number + ", even or odd (e/o)? >");
                char userChoice = scanner.next().toLowerCase().charAt(0);

                // Check accuracy
                boolean userGuessedEven = (userChoice == 'e');
                boolean isCorrect = (isEven == userGuessedEven);

                if (isCorrect) {
                    correctAnswers++;
                    System.out.println(number + " is " + typeString + ". You are correct.");
                } else {
                    System.out.println(number + " is " + typeString + ". That is incorrect.");
                }

                // Display current progress
                System.out.println("You answered " + correctAnswers + " correct out of " + i);
            }

            // End of round scoring
            System.out.println("Your Total Mark is " + correctAnswers + "/" + totalRounds);

            // Ask to try again
            System.out.print("Do you want to try again (y/n)?");
            playAgain = scanner.next().toLowerCase().charAt(0);
            System.out.println(); // Prints a blank line for clean spacing if they replay

        } while (playAgain == 'y');

        System.out.println("Thank you for playing!");
        scanner.close();
    }
}
