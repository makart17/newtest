package lectures.lecture11methoden;
public class OverloadingTest {
    private static void myPrint(int i) {
        System.out.println("Integer: " + i);
    }

    private static void myPrint(double i) {
        System.out.println("Double: " + i);
    }

    private static void myPrint(int i, int j) {
        System.out.println("Integer + Integer: " + i + " " + j);
    }

    private static void myPrint(int i, double j) {
        System.out.println("Integer + Double: " + i + " " + j);
    }

    private static void myPrint(double i, int j) {
        System.out.println("Double + Integer: " + i + " " + j);
    }

    public static void main(String[] args) {
        myPrint(10);
        myPrint(10D);
        myPrint(10, 'a');
        myPrint(10, 10D);
        myPrint(10F, 10);
    }
}