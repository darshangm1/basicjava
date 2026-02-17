package com.classmethods;

public class Addnumber {

	public static void main(String[] args) {
		
		Addnumber.add(10,20,30);
		
		
	}

	private static void add(int a, int b, int c) {
		
		int sum=a+b+c;
    System.out.println("addition of A,b,c is "+sum);
	}
}
