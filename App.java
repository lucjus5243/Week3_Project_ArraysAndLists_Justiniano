/*
 * Name: Lucas Justiniano
 * Date: March 19, 2026
 * Assignment: 3.2 Project - Arrays and Lists
 * Description: This application demonstrates calculator memory functions
 * using a single numeric memory value and a collection of up to 10 integers.
 */

import java.util.ArrayList;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Double singleMemory = null;
        ArrayList<Integer> numbers = new ArrayList<>();

        boolean running = true;

        System.out.println("Project Week 3 - Arrays and Lists - Lucas Justiniano");
        System.out.println("Welcome to the calculator memory application.");
        System.out.println("This program allows you to store one single numeric value");
        System.out.println("and manage a collection of up to 10 integers.");
        System.out.println();

        while (running) {
            displayMenu();
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();
            System.out.println();

            switch (choice) {
                case 1:
                    System.out.print("Enter a numeric value to store in single memory: ");
                    singleMemory = input.nextDouble();
                    System.out.println("Single memory value stored: " + singleMemory);
                    break;

                case 2:
                    if (singleMemory == null) {
                        System.out.println("No single memory value is currently stored.");
                    } else {
                        System.out.println("Single memory value: " + singleMemory);
                    }
                    break;

                case 3:
                    singleMemory = null;
                    System.out.println("Single memory value cleared.");
                    break;

                case 4:
                    System.out.print("Enter a new numeric value to replace the current memory: ");
                    singleMemory = input.nextDouble();
                    System.out.println("Single memory value replaced with: " + singleMemory);
                    break;

                case 5:
                    addValues(input, numbers);
                    break;

                case 6:
                    displayValues(numbers);
                    break;

                case 7:
                    System.out.println("Count of stored integers: " + numbers.size());
                    break;

                case 8:
                    removeValue(input, numbers);
                    break;

                case 9:
                    addValues(input, numbers);
                    break;

                case 10:
                    if (numbers.isEmpty()) {
                        System.out.println("No values are stored in the collection.");
                    } else {
                        System.out.println("Sum of values: " + getSum(numbers));
                    }
                    break;

                case 11:
                    if (numbers.isEmpty()) {
                        System.out.println("No values are stored in the collection.");
                    } else {
                        System.out.printf("Average of values: %.2f%n", getAverage(numbers));
                    }
                    break;

                case 12:
                    if (numbers.isEmpty()) {
                        System.out.println("No values are stored in the collection.");
                    } else {
                        System.out.println("Difference of first and last values: "
                                + getDifferenceFirstLast(numbers));
                    }
                    break;

                case 13:
                    running = false;
                    System.out.println("Thank you for using the calculator memory application.");
                    break;

                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }

            System.out.println();
        }

        input.close();
    }

    public static void displayMenu() {
        System.out.println("Menu");
        System.out.println("1. Store single memory value");
        System.out.println("2. Retrieve single memory value");
        System.out.println("3. Clear single memory value");
        System.out.println("4. Replace single memory value");
        System.out.println("5. Add integers to collection");
        System.out.println("6. Display all stored integers");
        System.out.println("7. Display count of stored integers");
        System.out.println("8. Remove an individual value from the collection");
        System.out.println("9. Add additional values if fewer than 10 exist");
        System.out.println("10. Get sum of all values");
        System.out.println("11. Get average of all values");
        System.out.println("12. Get difference of the first and last values");
        System.out.println("13. Quit");
    }

    public static void addValues(Scanner input, ArrayList<Integer> numbers) {
        if (numbers.size() >= 10) {
            System.out.println("The collection already contains 10 values.");
            return;
        }

        int remainingSpace = 10 - numbers.size();
        System.out.print("How many integers would you like to add? (1-" + remainingSpace + "): ");
        int amount = input.nextInt();

        if (amount < 1 || amount > remainingSpace) {
            System.out.println("Invalid amount entered.");
            return;
        }

        for (int i = 0; i < amount; i++) {
            System.out.print("Enter integer value #" + (numbers.size() + 1) + ": ");
            int value = input.nextInt();
            numbers.add(value);
        }

        System.out.println("Values added successfully.");
    }

    public static void displayValues(ArrayList<Integer> numbers) {
        if (numbers.isEmpty()) {
            System.out.println("No values are stored in the collection.");
            return;
        }

        System.out.println("Stored Values:");
        System.out.println("Index\tValue");

        for (int i = 0; i < numbers.size(); i++) {
            System.out.println(i + "\t" + numbers.get(i));
        }
    }

    public static void removeValue(Scanner input, ArrayList<Integer> numbers) {
        if (numbers.isEmpty()) {
            System.out.println("No values are stored in the collection.");
            return;
        }

        displayValues(numbers);
        System.out.print("Enter the index of the value to remove: ");
        int index = input.nextInt();

        if (index < 0 || index >= numbers.size()) {
            System.out.println("Invalid index entered.");
        } else {
            int removedValue = numbers.remove(index);
            System.out.println("Removed value: " + removedValue);
        }
    }

    public static int getSum(ArrayList<Integer> numbers) {
        int sum = 0;

        for (int value : numbers) {
            sum += value;
        }

        return sum;
    }

    public static double getAverage(ArrayList<Integer> numbers) {
        return (double) getSum(numbers) / numbers.size();
    }

    public static int getDifferenceFirstLast(ArrayList<Integer> numbers) {
        return numbers.get(0) - numbers.get(numbers.size() - 1);
    }
}