
package lectures.lecture10eingabe_vonkonsole;
import java.util.Scanner;

public class ReadIntegers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter an integer (exit with ^D):");
        while (scanner.hasNext()) {
            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                System.out.println(number);
            } else {
                String token = scanner.next();
                System.out.println("Wrong Input: " + token);
                if (token.equals("bye")) {
                    break;
                }
            }
        }
        System.out.println("Goodbye!");
    }

}

