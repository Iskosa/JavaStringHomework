package JavaStringHomework;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        System.out.println("Length: " + name.length());
        if (name.length() > 0) {
            System.out.println("First character: " + name.charAt(0));
            System.out.println("Last character: " + name.charAt(name.length() - 1));
        }
        System.out.println("Uppercase: " + name.toUpperCase());

        scanner.close();
    }
}
