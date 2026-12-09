package lectures.lecture09grafausgabe;

import codedraw.*;

public class TextTest {

    public static void main(String[] args) {
        int width = 400;
        int height = 300;
        CodeDraw canvas = new CodeDraw(width, height);
        canvas.drawText(width / 8.0, height / 6.0, "Hello");
        TextFormat format = canvas.getTextFormat();
        format.setFontSize(60);
        format.setFontName("Times New Roman");
        canvas.setColor(Palette.BLUE);
        canvas.drawText(width / 2.0, height / 6.0, "World");
        canvas.show(2000);
        for (int i = 0; i < 255; i++) {
            canvas.clear();
            canvas.setColor(Palette.fromRGB(i, 0, i));
            canvas.drawText(Math.random() * (width / 2.0), Math.random() * (height / 2.0), "Jump!");
            canvas.show(100);
        }

    }

}
