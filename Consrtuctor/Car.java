package com.constructor_1;

import java.util.Scanner;

public class Car {
	Scanner scanner=new Scanner(System.in);
	
	private String companyName;
	private String model;
	private int carNumber;
	private int sitter;
	private double price;
	
	public Car(String companyName,String model,
			    int carNumber,int sitter,double price) {
		
		setCompanyName(companyName);
		setModel(model);
		setcarNumber(carNumber);
		setSitter(sitter);
		setprice(price);
		dispalyDetails();
	}
	
	// non-parameterized constructor
	public Car() {
		acceptDetails();
		dispalyDetails();
	}
	public void setCompanyName(String n) { companyName=n; }
	public String getCompanyName() { return companyName; }
	
	public void setModel(String m) { model=m; }
	public String getModel() { return model; }
	
	public void setcarNumber(int n) { carNumber=n; }
	public int getcarNumber() { return carNumber; }
	
	public void setSitter(int n) { sitter=n; }
	public int getSitter() { return sitter; }
	
	public void setprice(double p) { price=p; }
	public double getprice() { return price; }
	
	public void acceptDetails() {
		System.out.println("car company name -: ");
		 setCompanyName(scanner.nextLine());
		System.out.println("car model -: ");
		 setModel(scanner.nextLine());
		System.out.println("car number -: ");
		setcarNumber(scanner.nextInt());
		System.out.println("car sitter -: ");
		setSitter(scanner.nextInt());
		System.out.println("car price -: ");
		setprice(scanner.nextDouble());
	}
	public void dispalyDetails() {
		System.out.println("--------------------------------------");
		System.out.println("car company name      -: "+getCompanyName());
		System.out.println("car model             -: "+getModel());
		System.out.println("car number            -: "+getcarNumber());
		System.out.println("car sitter            -: "+getSitter());
		System.out.println("car price             -: "+getprice());
		System.out.println("--------------------------------------");
		
	}
	
}
