package com.pluralsight;

import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        String[] quotes = {
            "Keep moving forward.",
            "Small steps every day.",
            "Learn, adapt, repeat.",
            "Mistakes teach progress.",
            "Curiosity drives discovery.",
            "Focus on the next right thing.",
            "Kindness scales well.",
            "Clarity beats cleverness.",
            "Action solves doubt.",
            "Build, measure, improve."
        };

        Scanner scanner = new Scanner(System.in);
        int option = -1;
        do {
            System.out.print("Please enter a number between 0 and 9 to see a famous quote (Enter -1 to quit): ");
            try {
                option = scanner.nextInt();
                System.out.println("Quote: " + quotes[option]);
            } catch (Exception e) {
                if (option == -1) {
                    System.out.println("Good bye!");
                } else {
                    System.out.println("Invalid input.");
                }
            }

        } while (option != -1);
        scanner.close();
    }
}
