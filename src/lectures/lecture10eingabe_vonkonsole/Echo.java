package lectures.lecture10eingabe_vonkonsole;

import java.util.Scanner;

public class Echo {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int lineNumber = 0;
        System.out.println("Please enter 10 lines: ");
        while (lineNumber < 10 && scanner.hasNextLine()) {
            String line = scanner.nextLine();
            System.out.println(lineNumber + ": " + line);
            lineNumber = lineNumber + 1;
        }
        System.out.println("Goodbye!");
    }

}
