package labs.loopsuben2;

public class quiz2pr {
    public static void main(String[] args) {
        printPattern(4,6,5);
        generateString("Helljchcghjjo", "World!");
        calculateSum(5,50);

    }
    static void printPattern(int n, int m, int k){
        int counter=0;
        for (int coloumns=0;coloumns<n;coloumns++){
            for (int row=0;row<m;row++){
                counter++;
                if (counter%k==0){
                    System.out.print("#");
                }else {
                    System.out.print("*");
                }
            }System.out.println("");
        }

    }

    static String generateString(String first, String second){
        String s=(first.length()>=second.length())?first:second;
        String result="";
        for (int i=s.length()-2;i>=0;i--){
            result+=s.charAt(i);
        }
        return result;
    }
    static String generateString(String input, int n) {
        String result = "";
        for (int i = 0; i < input.length() && i < n; i++) {   // не больше n и не дальше конца строки
            result += "*" + input.charAt(i);
        }
        return result;
    }

    private static int calculateSum(int start, int threshold) {
        if (start>=threshold){
            return 0;
        }
        return start+calculateSum(start+1,threshold-start);

    }

    private static int count(int first, int second) {
        if (first >= second) {
            return 0;
        }
        int current = (first % 2 == 0 && (first % 3 == 0 || first % 7 == 0)) ? 1 : 0;
        return current + count(first + 1, second);
    }

    private static int calculateSumm(int first, int second) {
        if (first >= second) {
            return 0;
        }
        int current = (first % 3 == 0 && first % 7 == 0) ? first : 0;
        return current + calculateSumm(first + 1, second);
    }





}
