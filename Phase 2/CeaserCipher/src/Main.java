import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int input = -1;
        while (input != 0) {
            System.out.println("Welcome to the Ceasar cipher encoder/decoder. Please make a selection");
            System.out.println("1. Encrypt Stinrg");
            System.out.println("2. Decrypt Stinrg");
            System.out.println("0. Exit Program");

            try{
                input = Integer.parseInt(sc.nextLine());
                if (input != 0) {
                    switch (input) {
                        case 1:
                            System.out.println("Please enter a string to encrypt");
                            String stringToEncrypt = sc.nextLine();
                            System.out.println("Please enter the cipher key");
                            int encryptionKey = Integer.parseInt(sc.nextLine());
                            System.out.println("The encrypted text is: " + encode(stringToEncrypt, encryptionKey));
                            break;
                        case 2:
                            System.out.println("Please enter a string to decrypt");
                            String stringToDecrypt = sc.nextLine();
                            System.out.println("Please enter the cipher key");
                            int decryptionKey = Integer.parseInt(sc.nextLine());
                            System.out.println("The decrypted text is: " + encode(stringToDecrypt, decryptionKey * -1));
                            break;
                    }
                }
            } catch (NumberFormatException e){
                System.out.println("Please enter a number");
            }
        }
    }

    public static String encode(String stringToEncode, int shift) {
        String encodedString = "";
        char[] charArray = stringToEncode.toCharArray();
        for (char c : charArray) {
            int tempShift = shift;
            if (c >= 'a' && c <= 'z') {
                if (shift > 0) {
                    if (c + shift > 'z') {
                        tempShift -= 26;
                    }
                } else if (shift < 0) {
                    if (c + shift < 'a') {
                        tempShift += 26;
                    }
                }
            } else if (c >= 'A' && c <= 'Z') {
                if (shift > 0) {
                    if (c + shift > 'Z') {
                        tempShift -= 26;
                    }
                } else if (shift < 0) {
                    if (c + shift < 'A') {
                        tempShift += 26;
                    }
                }
            }
            encodedString += (char) (c + tempShift);
        }
        return encodedString;
    }
}
