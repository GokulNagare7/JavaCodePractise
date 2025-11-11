package Javademo;

public class Countofletters
{
public static void main(String[] args) 
{
   String s ="gokul@751241kjhagrf";
   int letter =0,digit = 0,specialsymbol=0;
   for(int i=0;i<s.length();i++)
   {
	   char ch =s.charAt(i);
	   
	   if(Character.isLetter(ch))
	   {
		   letter++;
	   }
	   else if(Character.isDigit(ch))
	   {
		   digit++;
	   }
	   else
	   {
		   specialsymbol++;
	   }
	   
   }
   System.out.println("Letters" +letter);
   System.out.println("Digit "+digit);
   System.out.println("Special Symbol" +specialsymbol );
	   
   }
}

