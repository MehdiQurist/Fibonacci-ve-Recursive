package poliynomial;

		import java.util.Scanner;

		public class Fibonacci {

		    public static void main(String[] args) {
		        Scanner input = new Scanner(System.in);
		        System.out.print("Enter n: ");
		        int n = input.nextInt();
		        
		        System.out.println("Fibonacci using recursive function: " + fibonacciRecursive(n));
		        System.out.println("Fibonacci using matrix power: " + fibonacciMatrix(n));
		        System.out.println("Fibonacci using polynomial coefficients: " + fibonacciPolynomial(n));
		    }

		    public static int fibonacciRecursive(int n) {
		        if (n <= 1) {
		            return n;
		        }
		        return fibonacciRecursive(n - 1) + fibonacciRecursive(n - 2);
		    }

		    public static int fibonacciMatrix(int n) {
		        if (n == 0) {
		            return 0;
		        }
		        int[][] matrix = {{1, 1}, {1, 0}};
		        matrix = matrixPower(matrix, n - 1);
		        return matrix[0][0];
		    }

		    public static int[][] matrixPower(int[][] matrix, int n) {
		        if (n == 1) {
		            return matrix;
		        }
		        int[][] result = matrixPower(matrix, n / 2);
		        result = matrixMultiply(result, result);
		        if (n % 2 == 1) {
		            result = matrixMultiply(result, matrix);
		        }
		        return result;
		    }

		    public static int[][] matrixMultiply(int[][] a, int[][] b) {
		        int[][] result = new int[2][2];
		        result[0][0] = a[0][0] * b[0][0] + a[0][1] * b[1][0];
		        result[0][1] = a[0][0] * b[0][1] + a[0][1] * b[1][1];
		        result[1][0] = a[1][0] * b[0][0] + a[1][1] * b[1][0];
		        result[1][1] = a[1][0] * b[0][1] + a[1][1] * b[1][1];
		        return result;
		    }

		    public static int fibonacciPolynomial(int n) {
		        double root1 = (1 + Math.sqrt(5)) / 2;
		        double root2 = (1 - Math.sqrt(5)) / 2;
		        double coefficient1 = (Math.pow(root1, n) - Math.pow(root2, n)) / Math.sqrt(5);
		        double coefficient2 = (Math.pow(root1, n-1) - Math.pow(root2, n-1)) / Math.sqrt(5);
		      return (int) Math.round(coefficient1 - coefficient2);
		   
		    
		    
		    }
		
		
	}


