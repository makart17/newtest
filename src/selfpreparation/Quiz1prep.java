package selfpreparation;

public class Quiz1prep {
    public static void main(String[] args) {
//        quadrat(5);
//        help();
//        System.out.print(generateString("Hello", 5));
//        System.out.print(calculateSum(3,12));
//        printPattern(3,5,3);
//        rintPattern("ABCDEFG", "123");    p
        System.out.println(generateString("ABCDEFG", 2));
        System.out.print(calculateSum(14,57));

    }
    static String generateString(String input, int n){
        String result="";
        for (int i=0;i<input.length();i++){

            if ((i+1)%n==0){
                if (i+n>=input.length()){
                    result += input.charAt(i);

                }
                else {result=result+input.charAt(i)+"-";}
            }
        }return result;
    }

    private static int calculateSum(int first, int second) {
        if (second<=first){
            return 0;
        }
        int current=(first%3==0 && first%7==0)?first:0;
        return current+calculateSum(first+1, second);
    }


    static void printPattern(String text, String pattern){
        for (int i = 0; i < text.length(); i++) {
            System.out.print(text.substring(0,text.length()-i));
            for (int b = 0; b < i; b++) {
                System.out.print(pattern.charAt(b%pattern.length()));
            }
            System.out.println();
        }
    }


    static void printPattern(int n, int m, int k){
        for (int lines=0;lines<n;lines++) {
            for (int symbols = 0; symbols < m; symbols++) {
                if ((lines+symbols)%k==0){
                    System.out.print("#");
                }else {
                    System.out.print("*");
                }
            }System.out.println();
        }
    }

//    private static int calculateSum(int start, int threshold) {
//        if (start>=threshold){
//            return 0;
//        }
//        return start+calculateSum(start+1, threshold-start);
//    }

    static void help(){
        String text="hbckzhcbak";
        String pattern="123";
        for (int i=0;i<text.length();i++){
            System.out.print(text.substring(0,text.length()-i));
            for (int j=0;j<i;j++){
                System.out.print(pattern.charAt(j%3));
            }


            System.out.println();
        }
    }




    static void addexlnandmin(String s){
        for (int i=0;i<s.length();i++){
            if ((i+1)%3==0){
                System.out.print("-");
            }else {
                System.out.print(s.charAt(i));
            }
        }System.out.print("#");
    }
    static void quadrat(int n){
        for (int lines=0;lines<n;lines++){
            for (int symbols=0;symbols<n;symbols++){
                if (lines==0 || symbols==n-1){
                    System.out.print("#");
                } else if (lines==n-1 &&symbols==0) {
                    System.out.print("+");
                } else{
                    System.out.print("*");
                }
            }System.out.println();
        }
    }
}
