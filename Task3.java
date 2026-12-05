package JavaStringHomework;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        if (email.endsWith("@university.edu")) {
            System.out.println("Valid university email");
        } else {
            System.out.println("Invalid university email");
        }

        scanner.close();
    }
}
