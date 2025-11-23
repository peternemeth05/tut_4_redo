package shapes;

import java.awt.*;

public class Rectangle extends Shape {

    private int width;
    private int height;


    public Rectangle(int width, int height, Point point, Color color) {
        super(point, color);
        this.width = width;
        this.height = height;

    }

    @Override
    protected void draw(Graphics g) {
        g.setColor(color);
        g.fillRect(point.x , point.y, width, height);
    }


}
