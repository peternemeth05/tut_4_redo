package drawingUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ColorSelector extends JPanel {

    private Color color;
    private JButton button1;

    public ColorSelector() {
        color = new Color(0);
        button1 = new JButton("Color");

        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Color newColor = JColorChooser.showDialog(ColorSelector.this, "Choose Color", color);
                color = newColor;
                button1.setBackground(color);
            }
        });

        this.add(button1);

    }

    public Color getColor() {
        return color;
    }


}
