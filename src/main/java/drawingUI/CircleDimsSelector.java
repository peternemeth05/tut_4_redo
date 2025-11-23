package drawingUI;

import javax.swing.*;
import java.awt.*;

public class CircleDimsSelector extends JPanel {

    private JSlider slider;

    public CircleDimsSelector() {
        JPanel controls = new JPanel();
        controls.setLayout(new GridLayout(2,1));
        JLabel label = new JLabel("Circle Radius");
        slider = new JSlider(0, 100, 50);

        controls.add(label);
        controls.add(slider);

        this.add(controls);
    }

    public int getCurrentRadius() {
        return slider.getValue();
    }

}
