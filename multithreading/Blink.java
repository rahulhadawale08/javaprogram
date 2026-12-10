import java.awt.*;
class Blink implements Runnable{
Label l;
Frame f;
Blink(){
l=new Label("Blink Text");
f=new Frame("Hello");
f.add(l);
f.setSize(300,300);
f.setVisible(true);
new Thread(this).start();
}
public void run(){
try{
while(true){
l.setVisible(! l.isVisible());
Thread.sleep(500);
}
}catch(Exception e){
}
}
public static void main(String[] args){
new Blink();
}
}