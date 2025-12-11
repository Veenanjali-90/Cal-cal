package com.kodnest.interfaces;
import java.util.*;
public class MyCalculator implements Calci1, Calci2{
    Scanner sc = new Scanner(System.in);
	@Override
	public void add() {
		System.out.println("Enter two numbers : ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = a + b;
		System.out.println("Addition result is : " + c);
	}

	@Override
	public void sub() {
		System.out.println("Enter two numbers : ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = a - b;
		System.out.println("Subtraction result is : " + c);
		
	}

	@Override
	public void mul() {
		System.out.println("Enter two numbers : ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = a * b;
		System.out.println("Multiplication result is : " + c);
		
	}

	@Override
	public void div() {
		System.out.println("Enter two numbers : ");
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = a / b;
		System.out.println("Division result is : " + c);
		
	}

}
