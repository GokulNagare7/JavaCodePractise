package Javademo;

public class ReverseNumber 
{
 public static void main(String[] args) 
 { 
	 int n =123456789;
	 int a = 0;
	 while(n!=0) {
		 int d = n%10;
		 a= a*10+d;
		 n =n/10;
		 
		 
	 }
	 System.out.println("Reversed Number is :"+a);
	
}
}
