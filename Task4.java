package JavaStringHomework;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine().trim();

        if (firstName.length() > 0 && lastName.length() > 0) {
            System.out.println(firstName.toUpperCase().charAt(0) + "." + lastName.toUpperCase().charAt(0) + ".");
        }

        scanner.close();
    }
}
