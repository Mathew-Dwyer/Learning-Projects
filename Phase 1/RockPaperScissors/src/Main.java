import java.nio.channels.NotYetBoundException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] choices = {"Rock", "Paper", "Scissors"};

        int rounds = 0;
        int playerWins = 0;
        int playerLoses = 0;

        boolean validRounds = false;
        while (!validRounds) {
            try {
                System.out.println("How many rounds should a player need to win?");
                rounds = Integer.parseInt(sc.nextLine());
                validRounds = true;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number of at least 1");
            }
        }

        while (playerWins < rounds && playerLoses < rounds) {
            int computerChoice = (int) (Math.random() * 3);

            System.out.println("Current score: Player " + playerWins + " - Computer " + playerLoses);

            System.out.println("Make your choie:");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");

            try {
                int playerChoice = Integer.parseInt(sc.nextLine()) - 1;
                if (playerChoice == computerChoice) {
                    System.out.println("Tie!");
                } else {
                    switch (playerChoice) {
                        case 0:
                            if (computerChoice == 1) {
                                System.out.println("Paper beats rock. You lose!");
                                playerLoses++;
                            } else if (computerChoice == 2) {
                                System.out.println("Rock beats scissors. You win!");
                                playerWins++;
                            }
                            break;
                        case 1:
                            if (computerChoice == 2) {
                                System.out.println("Scissors beats paper. You lose!");
                                playerLoses++;
                            } else if (computerChoice == 0) {
                                System.out.println("Paper beats rock. You win!");
                                playerWins++;
                            }
                            break;
                        case 2:
                            if (computerChoice == 0) {
                                System.out.println("Rock beats scissors. You lose!");
                                playerLoses++;
                            } else if (computerChoice == 1) {
                                System.out.println("Scissors beats paper. You win!");
                                playerWins++;
                            }
                            break;
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number between 1 and 3");
            }
        }

        if (playerWins == rounds) {
            System.out.println("Congratulations! You win!");
        } else if (playerLoses == rounds) {
            System.out.println("Computer wins!");
        }
    }
}
