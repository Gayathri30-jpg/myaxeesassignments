package demo;

public class Conditional {

	public void terinary(int a,int b,int c,int d) {
	if(a>b){
		System.out.println(a);
	}
	else {
		System.out.println(b);
	}
      System.out.println((a>b) ? "A is Bigger" : "B is Bigger");
     
       int result = (a>b) ? ((a>c) ? a : c ) :((b>c) ? b : c);
       int x =(a>b && a>c && a>d) ? a: (b>c && b>c && b>d)?b: (c>d)?c:d;
       int y =(a>b) ? ((a>c) ? ((a>d) ? a : d) : ((c>d) ? c : d)):
    	   ((b>c) ? ((b>d) ? b : d) : ((c>d) ? c : d));       
     System.out.println(result);
     System.out.println(x);
	System.out.println(y);
	}
	


public static void main(String[] args) {
	  Conditional cd = new Conditional();
	  cd.terinary(200, 560, 780,980);
	
}
}

