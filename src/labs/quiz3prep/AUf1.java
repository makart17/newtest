package labs.quiz3prep;

public class AUf1 {

    private static String generate(String text, int n) {
        if (text.length() < n) {
            return text;
        }
        return generate(text.substring(1), n) + text.charAt(0) + generate(text.substring(1), n);
    }

    public static void main(String[] args) {
        System.out.println(generate("ABABABAB", 1));
    }
}
