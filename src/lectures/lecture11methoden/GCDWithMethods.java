package lectures.lecture11methoden;

public class GCDWithMethods {

    private static int gcd1(int a, int b) {
        int first = a;
        int second = b;
        if (first == 0) {
            return second;
        } else {
            while (second != 0) {
                if (first > second) {
                    first -= second;
                } else {
                    second -= first;
                }
            }
        }
        return first;
    }

    private static int gcd2(int a, int b) {
        if (a == 0) return b;
        else
            while (b != 0)
                if (a > b) a -= b;
                else b -= a;
        return a;

    }


    public static void main(String[] args) {
        System.out.println(gcd1(132, 1908));
        System.out.println(gcd2(132, 1908));
        System.out.println(gcd1(2640, 150000));
        System.out.println(gcd2(2640, 150000));
    }

}
