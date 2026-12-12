import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("How much is the total bill?");
        float bill = Float.parseFloat(sc.nextLine());

        System.out.println("What percentage tip would you like to leave?");
        float percentage = Float.parseFloat(sc.nextLine());

        System.out.println("Please enter the amount of people to split between:");
        int people = Integer.parseInt(sc.nextLine());

        float tip = bill * (percentage / 100);
        float total = tip + bill;
        float totalSplit = total/people;
        float tipSplit = tip/people;

        System.out.printf("The total bill (including tip) is: $%.2f\n", total);
        System.out.printf("Each persons split is: $%.2f (includes tip of $%.2f)", totalSplit, tipSplit);
    }
}

