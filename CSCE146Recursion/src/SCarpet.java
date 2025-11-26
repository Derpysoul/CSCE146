/*
 * Tommy Nguyen
 */
import java.awt.*;
import javax.swing.*;
import java.util.*;
public class SCarpet extends Canvas{//inheritance

	public static void main(String[] args) {
		JFrame frame = new JFrame("S Carpet");
		frame.setSize(900,900);
		SCarpet sp = new SCarpet();
		frame.add(sp);
		frame.setVisible(true);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}
	public void paint(Graphics g)
	{
		//Start at top left corner, with a size of 900
		drawCarpet(0,0,this.getSize().height,g);//this is the Canvas "SCarpet"
	}
	public void drawCarpet(int x, int y, int side, Graphics g) 
	{
		//Divide the regions into thirds
		int sub = side / 3;
		//Draw the center square
		g.fillRect(x+sub, y+sub, sub, sub);
		if(sub >= 3)
		{
			//Draw the top squares
			drawCarpet(x,y,sub,g);//top left, recursion
			drawCarpet(x+sub,y,sub,g);//top center
			drawCarpet(x+sub*2,y,sub,g);//top right
			
			drawCarpet(x,y+sub,sub,g);//top left, recursion
			drawCarpet(x+sub*2,y+sub,sub,g);//top center
			
			drawCarpet(x,y+sub*2,sub,g);//top right
			drawCarpet(x+sub,y+sub*2,sub,g);//top left, recursion
			drawCarpet(x+sub*2,y+sub*2,sub,g);//top center
		}
	}
}
