import java.util.Scanner;

public class fibonaccivsrecursion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner input = new Scanner(System.in);
		System.out.println("enter the  fibonacci numbers");
		int b = input.nextInt();

		int a = 15;
		for (int m = 0; m < a; m++) {
			System.out.println((m) + "" );
		}
		input.close();
	}

	public static int fibonacci(int a) {
		if (a == 0) {
			return 0;

		}

		else if (a == 1 || a == 2) {
			return 1;

		}

		else {
			return fibonacci(a - 1) + fibonacci(a - 2);

		}

	}

}
