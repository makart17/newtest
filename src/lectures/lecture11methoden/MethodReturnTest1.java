
package lectures.lecture11methoden;
public class MethodReturnTest1 {

    private static int calculate(int a, int b) {
        int result;
        result = 2 * (a + b);
        return result;
    }

    public static void main(String[] args) {
        int x, y;
        int result;
        result = calculate(10, 20);
        System.out.println("s = " + result);
        x = result + 10;
        y = result + result;
        System.out.println("x = " + x + ", y = " + y);
        result = calculate(x, y) + y;
        System.out.println("s = " + result);
    }

}
