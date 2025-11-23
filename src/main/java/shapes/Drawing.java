package shapes;

import javax.swing.*;
import java.awt.*;

public class Drawing extends Canvas {

    private ShapeDB shapeDB;

    public Drawing() {
        shapeDB = new ShapeDB();

    }

    public void paint(Graphics g) {
        shapeDB.drawShapes(g);
    }

    public void addCircle(int radius, Point point, Color color) {
        shapeDB.addCircle(new Circle( radius, point,  color));
    }

    public void addRectangle(int width, int height, Point point, Color color) {
        shapeDB.addRectangle(new Rectangle( width, height, point,  color));
    }

    public void addSquare(int sides, Point point, Color color) {
        shapeDB.addSquare(new Square(sides, point, color));
    }

    public int getCircleCount(){
        return shapeDB.getCircleCount();
    }
    public int getRectangleCount(){
        return shapeDB.getRectangleCount();

    }
    public int getSquareCount(){
        return shapeDB.getSquareCount();
    }

}
