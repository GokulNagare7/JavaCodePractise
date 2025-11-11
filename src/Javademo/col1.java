 package Javademo;

import java.util.ArrayList;
import java.util.Scanner;

public class col1 
{
	public static void main(String[] args) {
		ArrayList<Integer> al= new ArrayList<>();
		Scanner sc = new Scanner(System.in);
		int i;
		System.out.println("Enter the Five Numbers");
		for(i=0;i<5;i++) {
			al.add(sc.nextInt());
			
		}
		System.out.println("The given Values Are: ");
		for(Integer n :al )
		{
			System.out.println(n+ " ");
			
		}
		
		
	}
	

}
