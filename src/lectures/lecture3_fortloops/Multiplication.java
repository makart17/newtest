package lectures.lecture3_fortloops;

public class Multiplication {

    public static void main(String[] args) {
        int n = 10;
        System.out.print("*\t");

        for (int j=1;j<=n;j++){
            System.out.print("\t"+j);
        }
        System.out.println(" \n");

        for (int j=1;j<=n;j++){
            System.out.print(j+ "\t");
            for (int k=1;k<=n;k++){
                System.out.print("\t"+j*k);
            }
            System.out.println();

        }


    }

}
