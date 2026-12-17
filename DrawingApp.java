import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DrawingApp implements ActionListener {

    JFrame frame;
    DrawPanel drawPanel;
    JComboBox<String> shapeBox;
    JButton colorBtn;
    JButton clearBtn;

    public DrawingApp() {

        frame= new JFrame("Simple Drawing App");
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        drawPanel =new DrawPanel();

        JPanel topPanel= new JPanel();

        String[] shapes= {"Line", "Rectangle", "Oval"};
        shapeBox= new JComboBox<>(shapes);
        shapeBox.addActionListener(this);

        colorBtn =new JButton("Color");
        colorBtn.addActionListener(this);

        clearBtn =new JButton("Clear");
        clearBtn.addActionListener(this);

        topPanel.add(shapeBox);
        topPanel.add(colorBtn);
        topPanel.add(clearBtn);

        frame.add(topPanel,BorderLayout.NORTH);
        frame.add(drawPanel,BorderLayout.CENTER);

        frame.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource()== shapeBox) {
            drawPanel.setShape((String) shapeBox.getSelectedItem());
        }

        if (e.getSource()== colorBtn) {
            Color color= JColorChooser.showDialog(frame, "color section", Color.BLACK);
            if (color !=null) {
                drawPanel.setColor(color);
            }
        }

        if (e.getSource()== clearBtn) {
            drawPanel.clearAll();
        }
    }

    public static void main(String[] args) {
        new DrawingApp();
    }
}

