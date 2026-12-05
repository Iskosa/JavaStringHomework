package JavaStringHomework;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        if (username.length() >= 5 && !username.contains(" ")) {
            System.out.println("Valid username");
        } else {
            System.out.println("Invalid username");
        }

        scanner.close();
    }
}
