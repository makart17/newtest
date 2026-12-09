package labs.quiz3prep;

import java.util.Arrays;

public class Auf3 {
    public static void main(String[] args) {
//        create(2);
        create1(5);
    }
    static int[][] create(int n){
        int [][]result=new int[n][2*n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < 2*n; j++) {
                result[i][j]=(j%2==0)?i:i+1;
            }

        }
        System.out.println(Arrays.deepToString(result));
        return result;
    }

    static int[][] create1(int n){
        int [][]result=new int[n][n/2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n/2; j++) {
                result[i][j]=((i+j)%2==0)?0:1;
            }

        }
        System.out.println(Arrays.deepToString(result));
        return result;
    }

    static int[][] create3(int n){
        int [][]result=new int[n][n*2];
        for (int i = 0; i <n ; i++) {
            for (int j = 0; j <2*n ; j++) {
                result[i][j]=(j%2==0)?i:i+1;
            }
        }
        return result;
    }
}
