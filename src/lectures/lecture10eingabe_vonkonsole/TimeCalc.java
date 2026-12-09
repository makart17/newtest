package lectures.lecture10eingabe_vonkonsole;
import java.util.Scanner;

public class TimeCalc {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Please insert number of seconds: ");
        int seconds = input.nextInt();
        System.out.println(seconds + " seconds are "
                + (seconds / 3600) + " hour(s), "
                + (seconds % 3600 / 60) + " minutes and "
                + (seconds % 60) + " seconds");
    }

}
