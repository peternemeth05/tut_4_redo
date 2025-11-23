package shapes;

import java.awt.*;
import java.util.ArrayList;

public class ShapeDB {

    private ArrayList<Shape> shapes;

    public  ShapeDB() {
        shapes = new ArrayList<>();
    }

     void addCircle(Shape circle) {
        shapes.add(circle);
    }
     void addRectangle(Shape rectangle) {
        shapes.add(rectangle);
    }
     void addSquare(Shape square) {
        shapes.add(square);
    }

     void drawShapes(Graphics g){

        for (Shape shape : shapes) {
            shape.draw(g);
        }
    }

    int getCircleCount(){
        int count = 0;
        for (Shape shape : shapes) {
            if(shape instanceof Circle){
                count++;
            }
        }
        return count;
    }

    int getRectangleCount(){
        int count = 0;
        for (Shape shape : shapes) {
            if((shape instanceof Rectangle) && !(shape instanceof Square)){
                count++;

            }
        }
        return count;
    }

    int getSquareCount(){
        int count = 0;
        for (Shape shape : shapes) {
            if(shape instanceof Square){
                count++;
            }
        }
        return count;
    }


}
