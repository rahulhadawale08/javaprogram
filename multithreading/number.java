import java.awt.*;
import java.awt.event.*;
class number extends Frame implements Runnable{
TextField t;
Button b;
int i=1;
number(){
t=new TextField(20);
b=new Button("start");
add(t);
add(b);
setSize(400,400);
setVisible(true);
setLayout(new FlowLayout());
b.addActionListener(e ->new Thread(this).start());
}
public void run(){
try{
for( i=1;i<=100;i++){
t.setText(""+i);
Thread.sleep(100);
}
}catch(Exception e){
}
}
public static void main(String[] args){
new number();
}
}