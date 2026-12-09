package lectures.lecture11methoden;
public class MethodTest2 {

    private static void printLine() {
        for (int i = 0; i < 15; i++) {
            System.out.print("-");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        printLine();
        System.out.println("Hello World!");
        printLine();
        System.out.println("Hello EP1!");
        printLine();
    }

} 
