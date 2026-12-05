package JavaStringHomework;

import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        System.out.println(text.replace("Java", "Programming"));

        scanner.close();
    }
}
