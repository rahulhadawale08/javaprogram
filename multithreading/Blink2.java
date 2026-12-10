class Blink2 implements Runnable{
Label l;
Frame f;
Blink2(){
l=new Label("Rahul Hadawale",Label.CENTER);
f=new Frame("Blink text");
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
}catch(Exception e){
}
public static void main(String[]args){
new Blink2();
}
}
}