import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("What range should the random number be out of?");
        int range = 0;
        boolean validNumber = false;
        do {
            try {
                range = Integer.parseInt(sc.nextLine());
                if (range >= 2) {
                    validNumber = true;
                } else {
                    System.out.println("Please enter a number greater than 2");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number greater than 1");
            }
        } while (!validNumber);

        int randomNumber = (int) ((Math.random() * range) + 1);

        int numberOfGuesses = 0;
        boolean numberGuessed = false;

        while(!numberGuessed) {
            System.out.println("What is your guess?");
            try {
                int guess = Integer.parseInt(sc.nextLine());
                if (guess > range || guess < 1) {
                    System.out.println("Please enter a number between 1 and " + range);
                } else {
                    numberOfGuesses++;
                    if(guess == randomNumber) {
                        numberGuessed = true;
                        System.out.println("Correct!");
                    } else {
                        System.out.println("Incorrect guess, try again.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number greater than 0");
            }
        }

        System.out.println("You guessed the number in " + numberOfGuesses + " guesses.");
    }
}
