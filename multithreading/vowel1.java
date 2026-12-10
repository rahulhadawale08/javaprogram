class vowel1 extends Thread{
String str;

vowel1(String s){
str=s;
}
public void run(){
for(char c:str.toCharArray()){
if("AEIOU".indexOf(c) != -1)
System.out.println("Vowel:" + c);
}
} 
}\
public static void main(String[] args){
new vowel1("multithreading example").start();
}
}