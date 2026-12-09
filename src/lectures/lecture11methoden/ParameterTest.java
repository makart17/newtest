package lectures.lecture11methoden;
public class ParameterTest {

    private static void printMax(int a, int b) {
        if (a > b) {
            System.out.println(a);
        } else {
            System.out.println(b);
        }
    }

    public static void main(String[] args) {
        int x = 10;
        int y = 20;
        printMax(x, y);
        printMax(2 * 7, 3 + 4 + 5);
        //printMax(10L,10);
    }

}
