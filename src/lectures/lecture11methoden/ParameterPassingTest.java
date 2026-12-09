package lectures.lecture11methoden;
public class ParameterPassingTest {

    private static void test(int value) {
        System.out.println("test before increment: " + value);
        value++;
        System.out.println("test after increment: " + value);
    }

    public static void main(String[] args) {
        int x = 10;
        test(x);
        System.out.println("main: " + x);
        test(x);
        System.out.println("main: " + x);
    }

}
