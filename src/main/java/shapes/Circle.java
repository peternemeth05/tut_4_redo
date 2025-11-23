package shapes;

import java.awt.*;

public class Circle extends Shape {

    private int radius;


    public Circle(int radius, Point point, Color color) {
        super(point, color);
        this.radius = radius;

    }

    @Override
    protected void draw(Graphics g) {
        g.setColor(color);
        g.fillOval(point.x - radius, point.y - radius, 2 * radius, 2 * radius);
    }


}
