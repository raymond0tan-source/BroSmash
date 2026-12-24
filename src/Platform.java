import java.awt.Color;
import java.awt.Graphics;

public class Platform extends GameObject {

	public Platform (int x, int y, int width, int height) {
		setX(x);
		setY(y);
		setSize(width, height);
		setColor(Color.GRAY);
	}
	
//	public void paint(Graphics g) {
//		g.setColor(c);
//		g.fillRect(0,0, getWidth(), getHeight());
//	}
	
 	@Override
	public void act() {
		// TODO Auto-generated method stub
		
	}

}
