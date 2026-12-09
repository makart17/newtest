package lectures.lecture01_basics;

public class SeqientalChoice {
    public static void main(String[] args) {
        int x=3;
        int result;

        if (x<0){
            result = -1;
        } else if (x>0) {
            result = 1;
        } else {
            result=0;
        }

        System.out.println(result);
    }
}
