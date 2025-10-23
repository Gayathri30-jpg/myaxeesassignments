package demo;

public class IfCondition {
 
	public static void main(String[] args) {
	int mark=100;
		
		if( mark >=30 && mark<=100){
				System.out.println("pass");
		}
		else if(mark<=30 && mark<=0)
		{
			System.out.println("fail");
			
		}
		else if(mark >= 50 &&  mark <= 70)
		{
			System.out.println("average");
		System.out.println("Grade B");
		}
		else if(mark >=70 && mark <=100)
		{
			System.out.println("Grade A");
		}
		else
		{
			System.out.println("invalid mark");
		}
}}