import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DrawPanel extends JPanel implements MouseListener, MouseMotionListener {

    ArrayList<Shape> shapes =new ArrayList<>();

    int startX,startY;
    Shape tempShape;
    String shapeType ="Line";
    Color currentColor= Color.BLACK;

    public DrawPanel() {
        setBackground(Color.BLACK);
        addMouseListener(this);
        addMouseMotionListener(this);
    }

    public void setShape(String s) {
        shapeType = s;
    }

    public void setColor(Color c) {
        currentColor = c;
    }

    public void clearAll() {
        shapes.clear();
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Shape s : shapes) {
            s.draw(g);
        }

        if (tempShape != null) {
            tempShape.draw(g);
        }
    }

    public void mousePressed(MouseEvent e) {
        startX =e.getX();
        startY =e.getY();
    }

    public void mouseDragged(MouseEvent e) {
        int x= e.getX();
        int y =e.getY();

        if (shapeType.equals("Rectangle")) {
            tempShape = new Rectangle(startX, startY, x, y, currentColor);
        } else if (shapeType.equals("Oval")) {
            tempShape = new Oval(startX, startY, x, y, currentColor);
        } else {
            tempShape = new Line(startX, startY, x, y, currentColor);
        }

        repaint();
    }

    public void mouseReleased(MouseEvent e) {
        if (tempShape != null) {
            shapes.add(tempShape);
            tempShape = null;
        }
        repaint();
    }

    public void mouseClicked(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
    public void mouseMoved(MouseEvent e) {}
}

