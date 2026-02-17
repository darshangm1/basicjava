package com.classmethods;

public class Getfact {

	public static void main(String[] args) {
		
		Getfact.fact(5);
		
	}

	private static void fact(int n) {
		
		int prod=1;
		
		for(int i=1;i<=n;i++) {
			prod=prod*i;
		}
		System.out.println("factorial "+prod);
	}
	
}
