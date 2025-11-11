package Javademo;

public class numdigsymbol 
{
	public static void main(String[] args) {
		
	int letter=0,digit=0,specialsymbol=0,uppercase=0,lowercase=0;
	String ab="GokulNAgare9854167341709@$^%&*!";
   
    for(int i=0;i<ab.length();i++)
  {
    	char ch =ab.charAt(i);
    	if(Character.isLetter(ch))
    	{
    		letter++;
    		if(Character.isUpperCase(ch)) {
    			uppercase++;
    		}
    		else if(Character.isLowerCase(ch))
    		{
    			lowercase++;
    		}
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
    System.out.println("Letters Are : "+letter);
    System.out.println("UpperCaseLetters Are : "+uppercase);
    System.out.println("Lower Case Letters Are : "+lowercase);
    System.out.println("Digits Are : "+digit);
    System.out.println("Special Symbol :"+specialsymbol);
	}
}
	

	

