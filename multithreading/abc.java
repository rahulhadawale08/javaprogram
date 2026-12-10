class abc extends Thread{
String str;
abc(String s){
str=s;
}
public void run(){
for(char c:str.toCharArray()){
if("AEIOUaeiou".indexOf(c) != -1)
System.out.println("Vowel:"+c);
}
}

public static void main(String[]args){
new abc("multithreading").start();
}
}