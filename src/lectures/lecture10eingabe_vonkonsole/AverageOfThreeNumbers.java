package lectures.lecture10eingabe_vonkonsole;

import java.util.Scanner;

public class AverageOfThreeNumbers {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int a, b, c;
        System.out.print("First number: ");
        a = input.nextInt();
        System.out.print("Second number: ");
        b = input.nextInt();
        System.out.print("Third number: ");
        c = input.nextInt();
        System.out.println("Average = " + (a + b + c) / 3.0);
    }

}
