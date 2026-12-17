import java.awt.Color;
import java.awt.Graphics;

public abstract class Shape {
	int x1;
	int y1;
	int x2;
	int y2;
	Color color;
	
	
	public Shape(int x1, int y1, int x2, int y2, Color color) {
		super();
		this.x1 = x1;
		this.y1 = y1;
		this.x2 = x2;
		this.y2 = y2;
		this.color = color;
	}
	
	public abstract void draw(Graphics g);
	

}
