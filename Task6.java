package JavaStringHomework;

import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();

        if (word.length() >= 4) {
            String firstThree = word.substring(0, 3);
            String lastTwo = word.substring(word.length() - 2);
            System.out.println("First 3: " + firstThree);
            System.out.println("Last 2: " + lastTwo);
        } else {
            System.out.println("Word must have at least 4 characters.");
        }

        scanner.close();
    }
}
