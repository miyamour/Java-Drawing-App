import java.awt.Color;
import java.awt.Graphics;

public class Rectangle extends Shape {

	public Rectangle(int x1, int y1, int x2, int y2, Color color) {
		super(x1, y1, x2, y2, color);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void draw(Graphics g) {
		// TODO Auto-generated method stub
		
		
		 g.setColor(color);
		 
		// Mouse ile her yönde çizim yapılabildiği için x ve y değerlerini küçük olan noktaya göre ayarladım
		 //width ve height negatif olmasın diye mutlak değer kullandım   
		 int x = Math.min(x1, x2);
		 int y = Math.min(y1, y2); 
		 int w = Math.abs(x1 - x2);
		 int h = Math.abs(y1 - y2);

		 g.drawRect(x, y, w, h);
		}
	}
	

