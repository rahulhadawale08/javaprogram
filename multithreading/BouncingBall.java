import java.awt.*;
import java.util.*;
class BouncingBall extends Frame implements Runnable {
    int x=50,y=50,dx=5,dy=5; Color c=Color.red;
    BouncingBall() {
        setSize(400,300); setVisible(true);
        new Thread(this).start();
    }
    public void paint(Graphics g) {
        g.setColor(c);
        g.fillOval(x,y,40,40);
    }
    public void run() {
        Random r=new Random();
        try {
            while(true) {
                x+=dx; y+=dy;
                if(x<0||x>360){ dx=-dx; c=new Color(r.nextInt(255),r.nextInt(255),r.nextInt(255)); }
                if(y<30||y>260){ dy=-dy; c=new Color(r.nextInt(255),r.nextInt(255),r.nextInt(255)); }
                repaint();
                Thread.sleep(50);
            }
        } catch(Exception e){}
    }
    public static void main(String[] a){ new BouncingBall(); }
}
