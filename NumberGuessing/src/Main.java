import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("What range should the random number be out of?");
        int range = Integer.parseInt(sc.nextLine());

        int randomNumber = (int) ((Math.random() * range) + 1);
        System.out.println(randomNumber);

        int numberOfGuesses = 0;
        boolean numberGuessed = false;

        while(!numberGuessed) {
            System.out.println("What is your guess?");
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
        }

        System.out.println("You guessed the number in " + numberOfGuesses + " guesses.");
    }
}
