import java.awt.*;
import java.awt.event.*;
class number1 extends Frame implements Runnable {
TextField t;
Button b;
int n=1;
number1(){
t=new TextField(20);
b=new Button("start");
add(t);
add(b);
setLayout(new FlowLayout());
setSize(400,300);
setVisible(true);
b.addActionListener(e ->new Thread(this).start());
}
public void run(){
try{
for(int n=1;n<=100;n++){
t.setText("" + n);
Thread.sleep(5000);
}
}catch(Exception e){

}
}
public static void main(String[]args){
new number1();
}
}