package lectures.lecture11methoden;
public class MethodTest1 {

    private static void hello() {
        System.out.println("In hello");
    }

    public static void main(String[] args) {
        System.out.println("In main");
        hello();
        System.out.println("In main");
        hello();
        System.out.println("In main");
    }

}
