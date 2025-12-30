package Javademo;

import java.util.HashSet;

public class DuplicateString {

	public static void main(String[] args) {
		
		String str ="Programming is easry";
		
		HashSet<Character> set = new HashSet<Character>();
		HashSet<Character> Duplicates = new HashSet<Character>();
		for(char c: str.toCharArray())
		{
			if(!set.add(c))
			{
				Duplicates.add(c);
				
			}
			
		}
		System.out.println("Duplicates Present in the String: "+Duplicates);

	}

}
