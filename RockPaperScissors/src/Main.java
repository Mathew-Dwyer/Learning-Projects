import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] choices = {"Rock", "Paper", "Scissors"};
        int rounds = 0;
        int playerWins = 0;
        int playerLoses = 0;

        boolean invalidRounds = false;
        while (!invalidRounds) {
            try {
                System.out.println("How many rounds should a player need to win?");
                rounds = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number of at least 1");
            }
        }

        int computerChoice = (int) (Math.random() * 3);

    }
}
