package Javademo;

import java.util.Scanner;

public class RS1
{

	public static void main(String[] args) {
		System.out.println("Enter the String");
		Scanner sc =new Scanner(System.in);
		String str =sc.next();
		StringBuilder rev = new StringBuilder();
		for(int i=str.length()-1;i>=0;i--)
		{
			rev = rev.append(str.charAt(i));
			
		}
		System.out.println("Reversed string is :"+rev);
	}
}
