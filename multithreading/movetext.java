import java.awt.*;
class movetext implements Runnable{
Label l;Frame f; int x=50;
movetext(){
l=new Label("Move Text");
f=new Frame("Move");
f.setLayout(null);
l.setBounds(x,300,200,50);

f.setSize(300,300);
f.add(l);
f.setVisible(true);
new Thread(this).start();
}
public void run(){
try{
while(true){
x +=10;
l.setBounds(x,300,200,50);
Thread.sleep(500);
}
}catch(Exception e){
}
}
public static void main(String[]args){
new movetext();
}
}