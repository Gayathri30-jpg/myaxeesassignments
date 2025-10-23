package demo;

public class ReversePattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5;
        
        // Outer loop for the line/row change
        for(int i=n; i>=1; i--) {
             
            // Inner loop for the star printing
            for(int j=1; j<=i; j++) {
                 
                // Printing the star without changing the line
                System.out.print("*");
            }
             
            // Line/Row change
            System.out.println();
        }
}}