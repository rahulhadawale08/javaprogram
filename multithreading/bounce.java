import java.awt.*;
import java.util.*;
class bounce extends Frame implements Runnable{
int x=50;
int y=50;
int dx=5;
int dy=5;
Color c=Color.red;
bounce(){
setSize(400,400);
setVisible(true);
new Thread(this).start();
}
public void paint(Graphics g){
g.setColor(c);
g.fillOval(x,y,40,40);

}
public void run(){

Random r=new Random();
try{
while(true){
x +=dx;
y +=dy;
if(x<0||x>360){dx=-dx;c=new Color(r.nextInt(250),r.nextInt(250),r.nextInt(250));}
if(y<30||y>260){dy=-dy;c=new Color(r.nextInt(250),r.nextInt(250),r.nextInt(250));}
repaint();
Thread.sleep(50);
}
}catch(Exception e){


}
}
public static void main(String[] args){
new bounce();
}
}



