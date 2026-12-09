package lectures.lecture01_basics;

public class GrandinExample {
    public static void main(String[] args) {
        int grade =2;
        String text;

        if (grade==1){
            text="excellent";
        } else if (grade==2) {
            text="good";
        } else if (grade==3) {
            text="sufficient";
        } else if (grade==5) {
            text="insufficient";
        } else {
            text="no grade";
        }
        System.out.println("Your grade:"+text);
    }
}
