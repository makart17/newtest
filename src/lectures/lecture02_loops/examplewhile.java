package lectures.lecture02_loops;

public class examplewhile {
    public static void main(String[] args) {
        /* int i=0;
        System.out.println("Start:");
        while ( ++i<10){
            System.out.println("i="+i+"->"+ (i+1)+".Iteration");
            //i++;
        }
        System.out.println("Ende");
    }
         */

         /*int n=155;
        int count=0;
        while (n>=1){
            n/=2;
            count++;
        }
        System.out.println(count);
        */
        int i = 0;
        System.out.println("Start:");
        do {
            System.out.println("i= " + i + "->" + (i + 1) + ".iteration");
            //i++;

        } while (++i < 10);
        System.out.println("Ende");

        /*int i=0;
        if (i==0){
            System.out.println(0);
        }
        while (i>0){
            System.out.println(i%10);
            i= i/10;
        }*/

    }
}

