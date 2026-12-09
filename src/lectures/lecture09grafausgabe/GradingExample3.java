package lectures.lecture09grafausgabe;

public class GradingExample3 {

    public static void main(String[] args) {
        int grade = 1;  // Test data

        String text;
        switch (grade) {
            case 1:
                text = " excellent ";
                break;
            case 2:
                text = " good ";
                break;
            case 3:
                text = " satisfactory ";
                break;
            case 4:
                text = " sufficient ";
                break;
            case 5:
                text = " insufficient ";
                break;
            default:
                text = " no grade ";
        }

        System.out.println("Your grade: " + text);
    }

}
