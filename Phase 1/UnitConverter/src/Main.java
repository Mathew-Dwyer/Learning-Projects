import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to the unit converter! Please choose what type of unit to convert:");
        String menu = """
                1. Temperature
                2. Length
                3. Weight
                4. Volume
                0. Exit
                """;

        int selection;
        do {
            System.out.print(menu);
            selection = Integer.parseInt(sc.nextLine());

            switch (selection) {
                case 1:
                    convertTemperature(sc);
                    break;
                case 2:
                    convertLength(sc);
                    break;
                case 3:
                    convertWeight(sc);
                    break;
                case 4:
                    convertVolume(sc);
                    break;
                default:
                    System.out.println("Invalid selection. Please try again.");
                    break;
            }
        } while (selection != 0);
    }

    public static void convertTemperature(Scanner sc) {
        System.out.println("Which unit would you like to convert to?");
        System.out.println("1. Fahrenheit to Celsius");
        System.out.println("2. Celsius to Fahrenheit");
        System.out.println("0. Return to main menu");

        int selection = Integer.parseInt(sc.nextLine());

        switch (selection) {
            case 1:
                System.out.println("Enter the temperature in Fahrenheit:");
                double fahrenheit = Double.parseDouble(sc.nextLine());
                double celsius = (fahrenheit - 32) * 5/9;
                System.out.println(fahrenheit + "°F is equal to " + celsius + "°C");
                break;
            case 2:
                System.out.println("Enter the temperature in Celsius:");
                double celsius2 = Double.parseDouble(sc.nextLine());
                double fahrenheit2 = (celsius2 * 9/5) + 32;
                System.out.println(celsius2 + "°C is equal to " + fahrenheit2 + "°F");
                break;
            case 0:
                return;
        }
    }

    public static void convertLength(Scanner sc) {
    }

    public static void convertWeight(Scanner sc) {
    }

    public static void convertVolume(Scanner sc) {
    }
}
