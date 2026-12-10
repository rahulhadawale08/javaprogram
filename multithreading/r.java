class r extends Thread{
String str;
r(String s){
str=s;
}
public void run(){
for(char c:str.toCharArray()){
if("AEIOUaeiou".indexOf(c) !=-1)
System.out.println("vowel are :"+c);
}
}
public static void main(String[] args){
new r("multithreading example").start();
}
}