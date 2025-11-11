package Javademo;

public class reversedstring1 
{
public static void main(String[] args)
{
	String str ="Automation Testing";
	StringBuilder rev = new StringBuilder();
	for(int i=str.length()-1;i>=0;i--)
	{
		rev=rev.append(str.charAt(i));
	}
	System.out.println("Reversed String :"+rev);
	
}
}
