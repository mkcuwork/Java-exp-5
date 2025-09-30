package Assignment5;

import java.util.ArrayList;
import java.util.Scanner;

public class SumIntegers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        String input;

        System.out.println("Enter integers (type 'done' to finish):");

        while (true) {
            input = sc.nextLine();
            if (input.equalsIgnoreCase("done")) {
                break;
            }

            try {
                // Parse string to int and autobox into Integer
                Integer num = Integer.parseInt(input);
                numbers.add(num);  // Autoboxing
            } catch (NumberFormatException e) {
                System.out.println("Invalid input, enter a valid integer.");
            }
        }

        // Calculate sum using unboxing
        int sum = 0;
        for (Integer num : numbers) {
            sum += num;  // Unboxing
        }

        System.out.println("Sum of integers: " + sum);
        sc.close();
    }
}
