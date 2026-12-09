package labs.loopsuben2;

import java.lang.reflect.Array;

public class exercise {
    public static void main(String[] args){

//        ex2countdivisors(1,1);
//        drawstern(1,1);
//        drawstern2(1,1);
//        drawstern2_plusone(5);
//      drawterandminuses(5);
//       summeteiler(36);
//        befreundete_oder_nicht(17,55);
//       all_numbers_evenornot(226);
//        sortedornot(123335789);
//       drawquadrat(5);
        drawquadratwithplusminus(5);
        rigt_smthafter3("ackljlkdcjkld");
    }

    public static void ex1summe(){
        int summe=0;
        for (int i =-5;i<=30;i++){
            System.out.print(i+ " ");
            summe=summe+i;
        }System.out.print(summe);
    }
    //Es sollen nur noch alle ungeraden durch 9 teilbaren und durch 7 nicht teilbaren Zahlen ausgegeben werden.

    public static void ex2countdivisors(int x,int y){
        int summe=0;
        for (int i=x;i<y;i++){
            if (i%2 !=0 && i%9==0 && i%7!=0){
                summe=summe+i;
                System.out.print(i+" " );
            }

        }System.out.print("Summe :"+summe+"\n");


    }

    public static void drawstern(int x,int y){
        for (int i=0;i<x;i++){
            System.out.print("*");

            for (int j=0;j<y;j++){
                System.out.print("#");

            }
            System.out.println();
        }

    }

    public static void drawstern2(int x,int y){
        for (int i=0;i<x;i++){
            System.out.print("*");
            for (int j=0;j<16;j++){
                System.out.print("#");
            }
            System.out.println(" ");
        }

    }

    public static void drawstern2_plusone(int lines){
        int x=lines;
        for (int i=0;i<lines;i++){
            for (int j=0;j<i*2;j++){
                System.out.print("*");
            }
            System.out.println(" ");


        }

    }

    public static void drawterandminuses(int lines){
        int x=lines;

//        for (int i=0;i<lines;i++){
//            for (int g=0;g<i*2;g++){
//                if (i%2==0){
//                    System.out.print("-");
//                }else
//                    System.out.print("*");
//            }
//            System.out.println("");
//        }
        for (int i=0;i<lines;i++) {
            if (i%2!=1){
            for (int j=0;j<i*2;j++)
                System.out.print("-");
            }

            if (i%2!=0){
                for (int j=0;j<i*2;j++)
                    System.out.print("*");
            }
            System.out.println(" ");
        }

        }
        // Geben Sie die Summe der echten Teiler der Zahl num
        // (d.h., alle Teiler außer num selbst) auf der Konsole aus.
        //Die Variable num (vom Typ int) ist bereits definiert und kann im Code verwendet werden.
        // Sie können davon ausgehen, dass die Variable nur positive Werte annimmt.
        public static void summeteiler(int zahl){
        int summe=0;
        for (int i=1;i<zahl;i++){
            if (zahl%i==0){
                summe+=i;
            }
        }System.out.print("Resultat :"+summe);
        }

        public static void befreundete_oder_nicht(int num1,int num2){
            int summe1=0;
            int summe2=0;
            for (int i=1;i<num1;i++){
                if (num1%i==0) {
                    summe1 += i;
                }
            }

            for (int j=1;j<num2;j++){
                if (num2%j==0) {
                    summe2 += j;
                }
            }
            if (num1==summe2 && num2==summe1){
                System.out.println(num1+" und "+num2+ " sind befreundete Zahlen");
            }else{
                System.out.println(num1+" und "+num2+ " sind keine befreundeten Zahlen");
            }


        }

    public static void all_numbers_evenornot(int num) {
        boolean result = true;
        while (num > 0) {
            int digit = num % 10;

            if (digit % 2 != 0) {
                result = false;
                break;
            }
            num = num / 10;
        }
        System.out.print(result);
    }

    public static void sortedornot(int num){
        boolean result=true;
        int previousdigit=9;
        while (num>0){
            int digit=num%10;
            if (digit<=previousdigit){
                previousdigit=digit;
            }else {
                result=false;

            break;}
            num=num/10;
        }System.out.println(result);
    }


    public static void drawquadrat(int size) {
        for (int i = 1; i <= size; i++) {
            System.out.print(".");
            for (int j = 1; j < size; j++) {
                System.out.print(".");
            }System.out.println(" ");
        }
    }

    //Geben Sie in den Ecken das Zeichen + aus.
    //Geben Sie in der ersten und letzten Zeile das Zeichen - aus.
    //Geben Sie in der ersten und letzten Spalte das Zeichen | aus.
    //Geben Sie an den anderen Stellen des Quadrats das Zeichen . aus.

    public static void drawquadratwithplusminus(int size){
        for (int i=0;i<size;i++){
            for (int j=0;j<size;j++){
                if (i==0 ){
                    System.out.println("#");
                } else if (i==size-1 && j==0) {
                    System.out.print("+");
                }


            }
        }

    }

    public static void rigt_smthafter3(String s){

        for (int i=0;i<s.length();i++){
            if ((i+1)%3==0){
                System.out.print("-");
            }
            System.out.print(s.charAt(i));

        }
    }


}



