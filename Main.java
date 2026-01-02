import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Part 1: Sum of Even Numbers in ArrayList
        System.out.println("Enter the number of integers for the ArrayList (for sum of even numbers): ");
        int n = scanner.nextInt();
        
        ArrayList<Integer> numbers = new ArrayList<>();
        System.out.println("Enter the integers:");
        for (int i = 0; i < n; i++) {
            numbers.add(scanner.nextInt());
        }

        // Calculate sum of even numbers
        int sum = 0;
        for (int num : numbers) {
            if (num % 2 == 0) {
                sum += num;
            }
        }
        
        System.out.println("The sum of all even numbers is: " + sum);
        
        // Part 2: Reverse the List of Strings
        scanner.nextLine();  // Consume the leftover newline from nextInt()
        
        System.out.println("\nEnter the number of strings for the ArrayList (for string reversal): ");
        int m = scanner.nextInt();
        scanner.nextLine();  // Consume the leftover newline after nextInt()
        
        ArrayList<String> strings = new ArrayList<>();
        System.out.println("Enter the strings:");
        for (int i = 0; i < m; i++) {
            strings.add(scanner.nextLine());
        }
        
        // Reverse the list
        Collections.reverse(strings);
        
        System.out.println("Reversed List of Strings: " + strings);
        
        scanner.close();  // Close the scanner resource
    }
}
