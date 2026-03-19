package problems;
import java.util.Scanner;

public class Percentages {
	public static void main( String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Num:");
		double N=sc.nextDouble();
		System.out.print("Enter the percentage:");
		double X=sc.nextDouble();
		double result=(X/100)*N;
		System.out.println("result:"+result);
	}

}
