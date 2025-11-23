package drawingUI;

import javax.swing.*;
import java.awt.*;

public class ShapeSelector extends JPanel {

    private JRadioButton JRadioButton1;
    private JRadioButton JRadioButton2;
    private JRadioButton JRadioButton3;

    private ButtonGroup buttonGroup = new ButtonGroup();

    public ShapeSelector() {

        JRadioButton1 = new JRadioButton("Circle");
        JRadioButton2 = new JRadioButton("Rectangle");
        JRadioButton3 = new JRadioButton("Square");

        buttonGroup.add(JRadioButton1);
        buttonGroup.add(JRadioButton2);
        buttonGroup.add(JRadioButton3);




        this.add(JRadioButton1);
        this.add(JRadioButton2);
        this.add(JRadioButton3);

        JRadioButton1.setSelected(true);
    }


    public String getCurrentShape(){

        if (JRadioButton1.isSelected()){
            return JRadioButton1.getText();
        } else if (JRadioButton2.isSelected()) {
            return JRadioButton2.getText();
        } else if (JRadioButton3.isSelected()) {
            return JRadioButton3.getText();
        }
        return null;
    }




}
