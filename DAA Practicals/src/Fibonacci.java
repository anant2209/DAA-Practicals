
public class Fibonacci {
	
	public static void fibonacciIterative(int n) {
		int a=0, b=1;
		for(int i=0; i<n; i++) {
			System.out.println(a+" ");
			
		    int c=a+b;
			a=b;
			b=c;
		}
	}
	
	public static int fibonacciRecursive(int n) {
		if(n<=1) 
			return n;
		
	      return fibonacciRecursive(n-1)+fibonacciRecursive(n-2);
	
	}
	
	public static void printFibonacciSeries(int n ) {
		System.out.println("Fibonacci Series using recursion:");
		for(int i=0; i<n; i++) {
			System.out.print(fibonacciRecursive(i)+" ");
		}
		System.out.println();
	}
	public static void main(String[] args) {
		int n=10;
		fibonacciIterative(n);
		printFibonacciSeries(n);
		
	}

}
