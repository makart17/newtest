package labs.quiz3prep;

import java.util.Arrays;

public class Auf2 {
    public static void main(String[] args) {
//        generate(5);
//        generate2(5);
//        generate3(5);
        System.out.print(Arrays.toString(generate(10,30,5)));
    }

    private static int[] generate(int start, int end, int n) {
        int[] result = new int[n];
        int position = 0;
        for (int j = start; j <= end; j++) {
            if (j % 3 == 0 && j % 7 != 0) {
                result[position] = j;
                position++;
                if (position==n){
                    break;
                }


            }
        }
        return result;
    }

    static int[] generate(int n){
        int result[]=new int[2*n];

        for (int i = 0; i < result.length/2; i++) {
            result[i]=1+i;
        }
        for (int j = result.length/2; j < 2*n; j++) {
            result[j]=2*n-j;

        }System.out.println(Arrays.toString(result));
        return result;
    }

    static int[] generate2(int n){
        int result[]=new int[2*n];

        for (int i = 0; i < result.length; i++) {
            if (i<n){
                result[i]=i+1;
            }else if (i>=n){
                result[i]=n-(i%n);
            }
        }
        System.out.print(Arrays.toString(result));
        return result;
    }
    static int[] generate3(int n){
        int result[]=new int[2*n];

        for (int i = 0; i < result.length/2; i++) {
            result[i]=i+1;
            result[2*n-i-1]=i+1;
        }
        System.out.print(Arrays.toString(result));
        return result;
    }

    private static int[] generate(int start, int end) {
        int len=end-start+1;
        if (len<0){
            len=0;
        }

        int result[]=new int[len];

        for (int i = 0; i < result.length; i++) {
            result[i]=start+i;
        }return result;
    }
}
