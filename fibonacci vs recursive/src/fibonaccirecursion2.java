
public class fibonaccirecursion2 {
 
	private static long fibonaccicache;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int m= 50;
				
		fibonaccicache =   (m+1);
		
		System.out.println(fibonacci(m));     /* 0 1 1 2 3 5 8 13 21 34 55 89              */
		
	
	}

	private static long fibonacci(int m) {
		if(m <= 1) {
			return m;
		}
		long nthfibonacciNumber  = (fibonacci(m-1)+ fibonacci(m-2));
		fibonaccicache = nthfibonacciNumber;
		return nthfibonacciNumber;
	}



}
