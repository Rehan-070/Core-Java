import java.awt.*;
import java.applet.*;

public class Tri extends Applet{
    public void paint(Graphics g){
        g.drawString("TRIANGLE",50,50);
        g.drawLine(50,100,100,200);
        g.drawLine(50,100,30,250);
        g.drawLine(10,100,30,250);

    }
}