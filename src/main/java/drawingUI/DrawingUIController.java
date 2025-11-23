package drawingUI;

import shapes.Drawing;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class DrawingUIController {

    private JPanel controlsPanel;
    private JPanel mainPanel;
    private Drawing drawing;

    private ShapeSelector shapeSelector;
    private ColorSelector colorSelector;
    private CircleDimsSelector circleDimsSelector;
    private RectDimsSelector rectDimsSelector;
    private SquareDimsSelector squareDimsSelector;


    private JLabel circleLabel;
    private JLabel rectLabel;
    private JLabel sqrLabel;


    public DrawingUIController() {


        controlsPanel = new JPanel();
        mainPanel = new JPanel();
        drawing = new Drawing();

        // ---
        shapeSelector = new ShapeSelector();
        colorSelector = new ColorSelector();
        circleDimsSelector = new CircleDimsSelector();
        rectDimsSelector = new RectDimsSelector();
        squareDimsSelector = new SquareDimsSelector();


        circleLabel = new JLabel("Circles: 0");
        rectLabel = new JLabel("Rects: 0");
        sqrLabel = new JLabel("Squares: 0");

        JPanel statsPanel = new JPanel();
        statsPanel.setLayout(new GridLayout(3,1));
        statsPanel.add(circleLabel);
        statsPanel.add(rectLabel);
        statsPanel.add(sqrLabel);



        // -- DRAWING PANEL SETUP ---
        drawing.setBackground(Color.WHITE);
        drawing.setSize(500, 200);


        // --- CONTROLS PANEL SETUP ---
        controlsPanel.setLayout(new GridLayout(3,2));
        controlsPanel.add(shapeSelector);
        controlsPanel.add(colorSelector);
        controlsPanel.add(circleDimsSelector);
        controlsPanel.add(rectDimsSelector);
        controlsPanel.add(squareDimsSelector);
        controlsPanel.add(statsPanel);

        // --- MAIN PANEL SETUP ---
        mainPanel.setLayout(new GridLayout(2,1));
        mainPanel.add(controlsPanel);
        mainPanel.add(drawing);


        // -- MOUSE LISTERNER --
        drawing.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e){

                String shapeType = shapeSelector.getCurrentShape();
                Color color = colorSelector.getColor();
                Point point = new Point(e.getX(), e.getY());

                if(shapeType.equals("Circle")){

                    drawing.addCircle(circleDimsSelector.getCurrentRadius(), point, color);

                } else if (shapeType.equals("Rectangle")) {
                    int width = rectDimsSelector.getCurrentWidth();
                    int height = rectDimsSelector.getCurrentHeight();
                    drawing.addRectangle(width, height, point, color);


                } else if (shapeType.equals("Square")) {
                    int side = squareDimsSelector.getCurrentSide();
                    drawing.addSquare(side, point, color);
                }


                drawing.repaint();
                updateShapeStats();

            }


        });




    }

    private void updateShapeStats(){
        circleLabel.setText("Circles: " + drawing.getCircleCount());
        rectLabel.setText("Rects: " + drawing.getRectangleCount());
        sqrLabel.setText("Squares: " + drawing.getSquareCount());

    }

    public JPanel getControlsPanel() {
        return controlsPanel;
    }
    public JPanel getMainPanel() {
        return mainPanel;
    }


    private JPanel createLabeledPanel(JPanel jpanel, String labelText) {
        JLabel label1 = new JLabel(labelText);
        JPanel panel = new JPanel();

        panel.setLayout(new GridLayout(3,1));

        panel.add(label1);
        panel.add(jpanel);

        return panel;


    }

}
