class prio extends Thread{
public void run(){
System.out.println("Set Thread name:"+getName());
System.out.println("Set Thread priority:"+getPriority());
}
public static void main(String[]args){
prio t1=new prio();
t1.setName("Rahul");
t1.setPriority(10);
t1.start();
}
}
