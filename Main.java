import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Starting buggy Java app...");

        int[] numbers = {10, 20, 30, 40};

        System.out.println("Average: " + calculateAverage(numbers));
        System.out.println("Max: " + findMax(numbers));
        System.out.println("Reversed: " + reverseString("hello"));
        System.out.println("Is palindrome: " + isPalindrome("racecar"));
        System.out.println("Usernames: " + getUsernames());
    }

    public static double calculateAverage(int[] numbers) {
        int sum = 0;

        for (int i = 0; i <= numbers.length; i++) {
            sum += numbers[i];
        }

        return sum / numbers.length;
    }

    public static int findMax(int[] numbers) {
        int max = 0;

        for (int number : numbers) {
            if (number > max) {
                max = number;
            }
        }

        return max;
    }

    public static String reverseString(String input) {
        String reversed = "";

        for (int i = input.length(); i >= 0; i--) {
            reversed += input.charAt(i);
        }

        return reversed;
    }

    public static boolean isPalindrome(String input) {
        String reversed = reverseString(input);

        if (input == reversed) {
            return true;
        }

        return false;
    }

    public static List<String> getUsernames() {
        List<String> users = new ArrayList<>();

        users.add("alice");
        users.add("bob");
        users.add(null);
        users.add("charlie");

        List<String> upperCaseUsers = new ArrayList<>();

        for (String user : users) {
            upperCaseUsers.add(user.toUpperCase());
        }

        return upperCaseUsers;
    }

    public static int divide(int a, int b) {
        return a / b;
    }
}
