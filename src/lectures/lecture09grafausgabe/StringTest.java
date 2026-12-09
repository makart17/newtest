package lectures.lecture09grafausgabe;

public class StringTest {

    public static void main(final String[] args) {
        String s = "This is a test string!";
        System.out.println(s.length());
        System.out.println(s.isEmpty());
        System.out.println(s.charAt(2));
        System.out.println(s.startsWith("T"));
        System.out.println(s.indexOf('s'));
        System.out.println(s.lastIndexOf('s'));
        System.out.println(s.indexOf('s', 5));
        System.out.println(s.lastIndexOf('s', 14));
        System.out.println(s.indexOf("est"));
        System.out.println(s.replace('i', 'e'));
        System.out.println(s.substring(8));
        System.out.println(s.substring(5, 15));
        System.out.println(s.toLowerCase());
    }

}

