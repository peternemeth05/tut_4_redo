package shapes;

import java.awt.*;

public abstract class Shape {

    protected Point point;
    protected Color color;

    public Shape(Point point, Color color) {
        this.point = point;
        this.color = color;
    }

    abstract void draw(Graphics g);


}
