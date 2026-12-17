import java.awt.Color;
import java.awt.Graphics;

public class Oval extends Shape {

	public Oval(int x1, int y1, int x2, int y2, Color color) {
		super(x1, y1, x2, y2, color);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub
		g.setColor(color);
		 int x =Math.min(x1, x2);
	     int y =Math.min(y1, y2);
	     int w =Math.abs(x2 - x1);
	     int h =Math.abs(y2 - y1);

	     g.drawOval(x, y, w, h);
		
	}

}
