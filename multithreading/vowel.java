class vowel extends Thread{
String str;
vowel(String s){
str=s;
}
public void run(){
for(char c:str.toCharArray()){
if("AEIOUaeiou".indexOf(c) != -1)
System.out.println("vowel:"+ c);
}
}
public static void main(String[]args){
new vowel("Multithreading in java").start();
}
}