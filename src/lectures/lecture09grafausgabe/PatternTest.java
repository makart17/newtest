package lectures.lecture09grafausgabe;

import codedraw.*;

public class PatternTest {

    public static void main(String[] args) {
        int size = 400;
        CodeDraw canvas = new CodeDraw(size, size);
        canvas.setLineWidth(10);
        canvas.setCorner(Corner.ROUND);
        int numberOfLines = 8;
        int step = 20;
        for (int i = 1; i <= numberOfLines; i++) {
            int spacing = i * step;
            int oppositeSpacing = size - spacing;
            canvas.setColor(Palette.BLUE);
            canvas.drawLine(spacing, spacing, oppositeSpacing, spacing);
            canvas.setColor(Palette.GREEN);
            canvas.drawLine(spacing, oppositeSpacing, oppositeSpacing, oppositeSpacing);
        }
        canvas.show();
    }

}
