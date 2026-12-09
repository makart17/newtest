package lectures.lecture11methoden;
public class PrimeTest2 {

    private static boolean isPrime(int number) {
        boolean flag = number >= 2;
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                flag = false;
                break;
            }
        }
        return flag;
    }

    public static void main(String[] args) {
        System.out.println(isPrime(1));
        System.out.println(isPrime(4));
        System.out.println(isPrime(31));
        System.out.println(isPrime(99991));
    }

}
