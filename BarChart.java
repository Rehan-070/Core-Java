import java.awt.*;
import java.applet.*;

public class BarChart extends Applet
{
 int n=0;
 String label[];
 int value[];
 String a[];
 
 public void init() {
  
  setBackground(Color.RED);
  try {
   
   int n = Integer.parseInt(getParameter("Columns"));
   label = new String[n];
   value = new int[n];
   a =new String[n];
   label[0]  = getParameter("label1");
   label[1]  = getParameter("label2");
   label[2]  = getParameter("label3");
   label[3]  = getParameter("label4");
   label[4]  = getParameter("label5");
   a[0]  = getParameter("a1");
   a[1]  = getParameter("a2");
   a[2]  = getParameter("a3");
   a[3]  = getParameter("a4");
   a[4]  = getParameter("a5");
   value[0] = Integer.parseInt(getParameter("c1"));
   value[1] = Integer.parseInt(getParameter("c2"));
   value[2] = Integer.parseInt(getParameter("c3"));
   value[3] = Integer.parseInt(getParameter("c4"));
   value[4] = Integer.parseInt(getParameter("c5"));
  }
  catch(NumberFormatException e){}
 }
 public void paint(Graphics g)
 {
  for(int i=0;i<5;i++) {
   g.setColor(Color.BLUE);
   g.drawString(label[i],60,i*100+30);
   g.setColor(Color.YELLOW);
   g.drawString(a[i],80,i*100+40);
   g.setColor(Color.GREEN);
   g.fillRect(100,i*100+50,value[i],70);
  }
 }
}

