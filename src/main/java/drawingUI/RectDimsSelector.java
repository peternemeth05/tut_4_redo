package drawingUI;

import javax.swing.*;
import java.awt.*;

public class RectDimsSelector extends JPanel {

    private JSlider sliderW;
    private JSlider sliderH;

    public RectDimsSelector() {
        JPanel controls = new JPanel();
        JLabel label = new JLabel("Rect Width and Height");
        controls.setLayout(new GridLayout(3,1));

        sliderW = new JSlider(0, 100, 50);
        sliderH = new JSlider(0, 100, 50);

        controls.add(label);
        controls.add(sliderW);
        controls.add(sliderH);
        this.add(controls);

    }

    public int getCurrentHeight() {
        return sliderH.getValue();
    }
    public int getCurrentWidth() {
        return sliderW.getValue();
    }

}
