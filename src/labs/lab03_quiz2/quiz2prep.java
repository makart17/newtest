package labs.lab03_quiz2;

public class quiz2prep {
    static void main() {

    }

    static void printPattern(int n, int m, int k){
        int counter=0;

        for (int line=0;line<n;line++){
            counter++;
        }
            for (int symbol=0;symbol<m;symbol++){
                if (k==counter){
                    System.out.print("#");
                }else {
                    System.out.print("#");
                }
            }
            System.out.println();

    }
}
