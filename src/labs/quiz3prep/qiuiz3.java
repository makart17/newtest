package labs.quiz3prep;

import java.util.Arrays;

public class qiuiz3 {
    private static String generate(String text) {
        if (text.length() < 2) {
            return "";
        }
        if (text.charAt(0) < text.charAt(1)) {
            return "#" + generate(text.substring(2));
        }
        return text.charAt(0) + generate(text.substring(1));
    }

    static int[] generate(int start, int end){
        int []result=new int[end-start+1];
        for (int i=0;i<result.length;i++){
            result[i]=start+i;
        }
        return result;
    }

//    public static void main(String[] args) {
//        System.out.println(generate("Ab"));
//        System.out.print(Arrays.toString(generate(-4,4)));
//    }

    private static int first(int number, int threshold) {
        if (number <= 9) {
            return number;
        }
        int last = number % 10;
        if (last >= threshold) {
            last++;
        }
        return second(number / 10, threshold) + last;
    }

    private static int second(int number, int threshold) {
        if (number <= 9) {
            return number;
        }
        if (threshold < number % 10) {
            threshold++;
        }
        return first(number / 10, threshold);
    }

    public static void main(String[] args) {
        System.out.println(first(123456, 3));
    }
}
