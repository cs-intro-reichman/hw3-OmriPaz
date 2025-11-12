// Implements algebraic operations and the square root function without using 
// the Java operations a + b, a - b, a * b, a / b, a % b, and without calling 
// Math.sqrt. All the functions in this class operate on int values and
// return int values.

public class Algebra {
	public static void main(String args[]) {
	    // Tests some of the operations
	    System.out.println(plus(2,3));   // 2 + 3
	    System.out.println(minus(7,2));  // 7 - 2
   		System.out.println(minus(2,7));  // 2 - 7
 		System.out.println(times(3,4));  // 3 * 4
   		System.out.println(plus(2,times(4,2)));  // 2 + 4 * 2
   		System.out.println(pow(5,3));      // 5^3
   		System.out.println(pow(3,5));      // 3^5
   		System.out.println(div(12,3));   // 12 / 3    
   		System.out.println(div(5,5));    // 5 / 5  
   		System.out.println(div(25,7));   // 25 / 7
   		System.out.println(mod(25,7));   // 25 % 7
   		System.out.println(mod(120,6));  // 120 % 6    
   		System.out.println(sqrt(36));
		System.out.println(sqrt(263169));
   		System.out.println(sqrt(76123));
	}  

	// Returns x1 + x2
	public static int plus(int x1, int x2) {
		// Replace the following statement with your code
		if (x2 > 0) {
			for (int i = 1; i <= x2; i++){
			x1 += 1;
			}
		} else {
			for (int i = minus(0, 1); i >= x2; i--){
				x1 -= 1;
			}
		}
		return x1;
	}

	// Returns x1 - x2
	public static int minus(int x1, int x2) {
		// Replace the following statement with your code
		if (x2 == 0) {return x1;}
		if (x2 > 0) {
			for (int i = 1; i <= x2; i++){
				x1 -= 1;
			}
		} else {
			for (int i = minus(0, 1); i >= x2; i--){
				x1 += 1;
			}
		}
		
		return x1;
	}

	// Returns x1 * x2
	public static int times(int x1, int x2) {  
		// Replace the following statement with your code
		if (x2 == 0 | x1 == 0) {return 0;}
		int sum = 0;
		boolean positive = ((x1 > 0) & x2 > 0) | ((x1 < 0) & (x2 < 0));
		int abs2;

		if (x2 < 0) {abs2 = minus(0, x2);}
		else {abs2 = x2;}

		for (int i = 1; i <= abs2; i++) {
			sum = plus(sum, x1);
		}

		if (positive) {
			if (sum < 0) {return minus(0, sum);}
			else {return sum;}
		}
		else {
			if (sum < 0) {return sum;}
			else {return minus(0, sum);}
		}
	}

	// Returns x^n (for n >= 0)
	public static int pow(int x, int n) {
		// Replace the following statement with your code
		int sum = 1;
		for (int i = 1; i <= n; i++) {
			sum  = times(sum, x);
		}
		return sum;
	}

	// Returns the integer part of x1 / x2 
	public static int div(int x1, int x2) {  // -5, -10
		// Replace the following statement with your code
		int res = 0;
		int ind = 0;
		boolean positive = ((x1 > 0) & x2 > 0) | ((x1 < 0) & (x2 < 0));

		int abs1;
		int absres = res;
		if (x1 < 0) {abs1 = minus(0, x1);}
		else {abs1 = x1;}

		while (absres < abs1) {
			res = plus(res, x2);
			ind++;
			if (res < 0) {
				absres = minus(0, res);
			} else {absres = res;}
			
		} 
		if (res > abs1) {
			ind -= 1;
		}
		if (positive) {
			if (ind < 0) {return minus(0, ind);} 
			else {return ind;}
		}
		else {
			if (ind < 0) {return ind;}
			else {return minus(0, ind);}
		}
	}

	// Returns x1 % x2
	public static int mod(int x1, int x2) {
		// Replace the following statement with your code

		return minus(x1, times(x2, div(x1, x2)));
	}	

	// Returns the integer part of sqrt(x) 
	public static int sqrt(int x) {
		int i = 0;
		while (pow(i, 2) < x) {
			i++;
		}
		if (pow(i, 2) == x) {
			return i;
		} else {return minus(i, 1);}
	}	  	  
}