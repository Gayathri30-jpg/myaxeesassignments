package demo;

public class PatternwithForLoop {

	public static void main(String[] args) {
	
		int n =0;
		for(int i=1; i<=5; i++) {
			for(int j = 5-i; j >0; j--)
{
			System.out.print(" ");
			}
      for(int k =1; k<i+1; k++) {
	++n;
	System.out.print(k+" ");
}
      System.out.println();
}
		for(int i=1; i<5;i++)
		{
			for(int j= 0 ;j<i; j++) {
				
				System.out.print(" ");
			}
			
			for(int k =1; k<6-i; k++)
			{
				System.out.print(k+" ");
			}
			System.out.println();
		}
}
}