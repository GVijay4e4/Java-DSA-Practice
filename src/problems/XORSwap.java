package problems;

public class XORSwap {

	public static void main(String[] args) {
		int a = 19;    // 10011
		int b = 25;    // 11001
		//for Swapping two numbers by ^ XOR bitwise operator without temp variable 
		a = a^b;       //a=01010
		b = a^b;       // now b=10011
		a = a^b;       // a =11001
		System.out.println("a = "+a);
		System.out.println("b = "+b);
	}

}
