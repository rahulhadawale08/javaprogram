class rvowel extends Thread{
String str;
rvowel(String s){str=s;}
public void run(){
for(char c:str.toCharArray()){
if("AEIOUaeiou".indexOf(c) != -1)
System.out.println("Vowel:"+ c);
}
}
public static void main (String[] args){
new rvowel("multithreading example:").start();
}
}