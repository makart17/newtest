package lectures.lecture11methoden;
public class MethodTest3 {

    private static void printLine() {
        for (int i = 0; i < 15; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    private static void printMessage() {
        printLine();
        System.out.println("Hello World!");
        printLine();
    }

    public static void main(String[] args) {
        System.out.println("In main");
        printMessage();
        System.out.println("In main");
    }

}
