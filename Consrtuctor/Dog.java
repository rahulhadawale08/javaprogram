package com.constructor_1;

public class Dog {
	
	private String name;
	private String color;
	
	
	public void setName(String n) { name=n; }
	public String getName() { return name; }

	public void setColor(String c) { color=c; }
	public String getColor() { return color; }
	
	public Dog(String n,String c) {
		name=n;
		color=c;
		display();
	}
	public void display() {
		System.out.println("Dog name -: "+getName());
		System.out.println("Dog color -: "+getColor());
	}
}
