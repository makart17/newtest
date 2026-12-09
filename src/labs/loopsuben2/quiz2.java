package labs.loopsuben2;
public class quiz2 {
    public static void main(String[] args) {
        generateString("Hello","World");
//        squeeze("asswholeassas",'s');
//        printpattern(5,8,2);
//        gcd(153,36);
//
//        int x = 123456;
//        double y = 2947365.28;
//        char c = '#';
//        String text = String.format("Inhalt: x = %10d y = %15.5f c = %5c", x, y, c);
//        System.out.println(text);
//        System.out.printf("Inhalt: x = %0+10d y = %10.1f c = %c", x, y, c);



    }
    static String generateString(String first, String second){
        String s=(second.length()>first.length())?second:first;
        String result="";
        if (first.length()==second.length()){
            result +=first.substring(1)+first.charAt(0);

            System.out.print(result);
        }
        return result;
    }



    private static String squeeze(String s, char c) {
        if (s.isEmpty()) {
            return s;
        }
        if (s.charAt(0) == c) {
            return squeeze(s.substring(1), c);
        }
        return s.charAt(0) + squeeze(s.substring(1), c);
    }

    public static void printpattern(int n,int m,int k){
        int counter=0;
        for (int line=0;line<n;line++){
            for (int symbol=0;symbol<m;symbol++){
                counter++;
                if (counter%k==0){
                    System.out.print("#");

                }else {
                    System.out.print("*");
                }


            }
            System.out.println("");
        }
    }



    private static int gcd(int a, int b) {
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
}
