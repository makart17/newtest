package lectures.lecture11methoden;
public class MethodTest4 {

    private static void printLine(int length) {
        for (int i = 0; i < length; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printLine(10);
        System.out.println("Hello World!");
        printLine(15);
        System.out.println("Hello EP1!");
        printLine(20);
    }

} 
