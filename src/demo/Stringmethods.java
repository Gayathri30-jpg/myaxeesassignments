package demo;

public class Stringmethods {
	public static void main(String[]args) {
		String name = "Riya";
		System.out.println(name);
		String name1 = "Shiv";
		char[] charArray = name1.toCharArray();
	for(int i=name1.length()-1;i>=0;i--)
	{
		System.out.print(charArray[i]);
		System.out.println();
	}
	if(name.contains(name1)) {
		System.out.println("true");
		
	}
	else
	{
		
		System.out.println("false");
	}
	
	}
	}
	

