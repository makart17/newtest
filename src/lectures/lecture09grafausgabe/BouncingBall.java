package lectures.lecture09grafausgabe;

import codedraw.*;

public class BouncingBall {
    public static void main(String[] args) {
        int width = 400;
        int height = 400 ;
        CodeDraw canvas = new CodeDraw(width, height);
        double rx = width / 2.0, ry = height / 3.0;
        double vx = 3.0, vy = 5.0;
        double radius = 10;
        while (!canvas.isClosed()) {
            if (rx + vx > width - radius || rx + vx < radius) {
                vx = -vx;
            }
            rx = rx + vx;
            if (ry + vy > height - radius || ry + vy < radius) {
                vy = -vy;
            }
            ry = ry + vy;
            canvas.clear();
            canvas.fillCircle(rx, ry, radius);
            canvas.show(10);
        }


        System.out.println("Here");
    }
} 
