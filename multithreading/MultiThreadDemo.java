class Fibonacci extends Thread {
    public void run() {
        int a=0,b=1,c;
        System.out.print("Fibonacci: ");
        for(int i=1;i<=10;i++) {
            System.out.print(a+" ");
            c=a+b; a=b; b=c;
        }
        System.out.println();
    }
}
class Reverse extends Thread {
    public void run() {
        System.out.print("Reverse: ");
        for(int i=20;i>=1;i--) System.out.print(i+" ");
        System.out.println();
    }
}
class MultiThreadDemo {
    public static void main(String[] args) {
        new Fibonacci().start();
        new Reverse().start();
    }
}
