
package lectures.lecture10eingabe_vonkonsole;
import java.util.Scanner;

public class ReadInteger {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Please enter a number: ");
        if (scanner.hasNextInt()) {
            int i = scanner.nextInt();
            System.out.println(i);
        } else {
            System.out.println("Input is not a number!");
        }
        scanner.close();
    }

}
