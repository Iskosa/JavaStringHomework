package JavaStringHomework;

import java.util.Scanner;

public class TaskC {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String word = scanner.nextLine();

        String seen = "";
        String result = "";

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (seen.indexOf(ch) == -1) {
                seen += ch;
                int count = 0;
                for (int j = 0; j < word.length(); j++) {
                    if (word.charAt(j) == ch) {
                        count++;
                    }
                }
                if (result.length() > 0) {
                    result += ", ";
                }
                result += ch + ":" + count;
            }
        }

        System.out.println(result);

        scanner.close();
    }
}
