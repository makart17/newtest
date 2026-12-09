package lectures.lecture11methoden;
public class PrimeTest {

    private static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPrime(1));
        System.out.println(isPrime(4));
        System.out.println(isPrime(31));
        System.out.println(isPrime(99991));
    }

}
