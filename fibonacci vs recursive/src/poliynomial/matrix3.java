package poliynomial;

public class matrix3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		
	
	
		 
		}

		private static long[][] matrixPower(long[][] M, int n) {
		    if (n == 1) {
		        return M;
		    }
		    if (n % 2 == 0) {
		        long[][] sqrtM = matrixPower(M, n/2);
		        return matrixMultiply(sqrtM, sqrtM);
		    } else {
		        long[][] sqrtM = matrixPower(M, (n-1)/2);
		        return matrixMultiply(matrixMultiply(sqrtM, sqrtM), M);
		    }
		}

		private static long[][] matrixMultiply(long[][] A, long[][] B) {
		    int m = A.length;
		    int n = B[0].length;
		    long[][] C = new long[m][n];
		    for (int i = 0; i < m; i++) {
		        for (int j = 0; j < n; j++) {
		            for (int k = 0; k < B.length; k++) {
		                C[i][j] += A[i][k] * B[k][j];
		            }
		        }
		    }
		    return C;
		}
		
	}


