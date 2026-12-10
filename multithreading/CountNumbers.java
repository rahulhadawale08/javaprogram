import java.awt.*;
import java.awt.event.*;
class CountNumbers extends Frame implements Runnable {
    TextField t; Button b; int n=1;
    CountNumbers() {
        t=new TextField(20); b=new Button("Start");
        setLayout(new FlowLayout());
        add(t); add(b);
        setSize(300,150); setVisible(true);
        b.addActionListener(e -> new Thread(this).start());
    }
    public void run() {
        try {
            for(n=1;n<=100;n++){
                t.setText(""+n);
                Thread.sleep(1000);
            }
        }catch(Exception e){}
    }
    public static void main(String[] a){ new CountNumbers(); }
}
