package com.at.week1;

import java.util.Scanner;

import com.at.week1.ex2.Login;

/**
 * @author andrellethompson
 * @since Sep 5 2025
 * This is a welcome class
 */

public class Welcome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Welcome to Java");
		Scanner sc = new Scanner(System.in);
		
		System .out.println("Enter the first No");
		int no1 = sc.nextInt();
		
		System .out.println("Enter the second No");
		int no2 = sc.nextInt();
		
		System .out.println("Enter the third No");
		int no3 = sc.nextInt();
		
		System .out.println("Enter the fourth No");
		int no4 = sc.nextInt();
		
		System .out.println("Enter the fifth No");
		int no5 = sc.nextInt();
		
		System .out.println("Enter the sixth No");
		int no6 = sc.nextInt();
		
		int average = (no1 + no2 + no3 + no3 + no4 + no5 + no6) / 6;
		
		System.out.println("The average of the grades is: " + average);
		
		String username = sc.next();
		
		Login l1 = new Login();
		
		l1.setUsername(username);
		
		System.out.println(l1.getUsername());
		
		sc.close();
	}

}
