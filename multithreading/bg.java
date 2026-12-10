import java.awt.*;
import java.util.*;
class bg extends Frame implements Runnable{
bg(){
setSize(400,300);
setVisible(true);
new Thread(this).start();
}
public void run(){
Random r=new Random();
try{
while(true){
setBackground(new Color(r.nextInt(250),r.nextInt(250),r.nextInt(250)));
Thread.sleep(500);
}
}catch(Exception e){
}
}
public static void main(String[]args){
new bg();
}
}