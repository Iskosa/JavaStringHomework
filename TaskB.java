package JavaStringHomework;

import java.util.Scanner;

public class TaskB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        String encoded = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Y') {
                encoded += (char) (ch + 1);
            } else if (ch == 'Z') {
                encoded += 'A';
            } else {
                encoded += ch;
            }
        }

        System.out.println(encoded);

        scanner.close();
    }
}
