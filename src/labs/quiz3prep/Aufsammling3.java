package labs.quiz3prep;

/*
    Aufgabe 2) Zweidimensionale Arrays
*/

import java.util.Arrays;

public class Aufsammling3 {

    private static void transformArrayRows(int[][] workArray) {
        for (int i = 0; i < workArray.length ; i++) {
            int [] row=workArray[i];
            int  newlengthofnewarray=0;
            for (int j = 0; j < row.length/2; j++) {
                int left=row[j];
                int right=row[row.length-j-1];

                if ((left+right)%2==0){
                    newlengthofnewarray++;
                }else {
                    newlengthofnewarray++;
                    newlengthofnewarray++;
                }
            }

            if (row.length%2==1){
                newlengthofnewarray++;
            }
            int[]newrow=new int[newlengthofnewarray];

            int pos=0;
            for (int j = 0; j <row.length/2; j++) {
                int left=row[j];
                int right=row[row.length-j-1];

                if ((left+right)%2==0){
                    newrow[pos]=left+right;
                    pos++;
                }else {
                    newrow[pos]=left;
                    newrow[pos+1]=right;
                    pos=pos+2;
                }

            }
            if (row.length%2==1){
                newrow[pos]=row[row.length/2];
            }
            workArray[i]=newrow;

        }
    }

    //Vorgegebene Methode - BITTE NICHT VERÄNDERN!
    private static void printArray(int[][] inputArray) {
        if (inputArray != null) {
            for (int i = 0; i < inputArray.length; i++) {
                for (int j = 0; j < inputArray[i].length; j++) {
                    System.out.print(inputArray[i][j] + "\t");
                }
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {

        System.out.println("-----");
        int[][] array1 = new int[][]{{3, 1, 4, 1, 5}, {2, 7, 1, 8}, {6}, {}, {9, 3, 2, 4, 7, 1}};
        System.out.println("Before:");
        printArray(array1);
        transformArrayRows(array1);
        assert (Arrays.deepEquals(array1, new int[][]{{8, 2, 4}, {10, 8}, {6}, {}, {10, 10, 6}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");

        array1 = new int[][]{{1, 2, 5, 3, 2}, {0, 2, 2, 1}, {}, {1, 3}};
        System.out.println("Before:");
        printArray(array1);
        transformArrayRows(array1);
        assert (Arrays.deepEquals(array1, new int[][]{{1, 2, 2, 3, 5}, {0, 1, 4}, {}, {4}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");

        array1 = new int[][]{{6, 9, 3, 4, 8}, {2, 7, 1, 9}, {1, 2, 3, 4}, {4, 2, 6, 8, 1}};
        System.out.println("Before:");
        printArray(array1);
        transformArrayRows(array1);
        assert (Arrays.deepEquals(array1, new int[][]{{14, 9, 4, 3}, {2, 9, 8}, {1, 4, 2, 3}, {4, 1, 10, 6}}));
        System.out.println("-----");
        System.out.println("After:");
        printArray(array1);
        System.out.println("-----");
    }
}


