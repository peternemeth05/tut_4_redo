package drawingUI;

import javax.swing.*;
import java.awt.*;

public class SquareDimsSelector extends JPanel {

    private JSlider slider;

    public SquareDimsSelector() {
        JPanel controls = new JPanel();
        controls.setLayout(new GridLayout(2,1));
        JLabel label = new JLabel("Square Side");
        slider = new JSlider(0, 100, 50);

        controls.add(label);
        controls.add(slider);

        this.add(controls);
    }

    public int getCurrentSide() {
        return slider.getValue();
    }

}
