package JavaStringHomework;

import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();

        if (word.length() == 0) {
            System.out.println("The word is empty.");
        } else {
            char mostFrequent = word.charAt(0);
            int maxCount = 0;

            for (int i = 0; i < word.length(); i++) {
                char current = word.charAt(i);
                int count = 0;

                for (int j = 0; j < word.length(); j++) {
                    if (word.charAt(j) == current) {
                        count++;
                    }
                }

                if (count > maxCount) {
                    maxCount = count;
                    mostFrequent = current;
                }
            }

            System.out.println("Most frequent character: " + mostFrequent + " (" + maxCount + ")");
        }

        scanner.close();
    }
}
