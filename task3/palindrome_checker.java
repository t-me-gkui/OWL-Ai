package task3;
import java.util.Scanner;

public class palindrome_checker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Do you want to enter your own text? (yes/no): ");
        String answer = scanner.nextLine().trim().toLowerCase();

        String input;
        if (answer.equals("yes") || answer.equals("y")) {
            System.out.print("Enter the text to check: ");
            input = scanner.nextLine();
        } else {
            input = "racecar";
            System.out.println("Using default input: " + input);
        }

        String reversed = reverseString(input);

        if (input.equals(reversed)) {
            System.out.println(input + " is a palindrome.");
        } else {
            System.out.println(input + " is not a palindrome.");
        }

        scanner.close();
    }

    private static String reverseString(String text) {
        StringBuilder builder = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            builder.append(text.charAt(i));
        }
        return builder.toString();
    }
}
