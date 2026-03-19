package problems;
import java.util.Scanner;

public class proInc {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Org Num");
		double N = sc.nextDouble();
		System.out.println("Enter Perc");
		double X = sc.nextDouble();
		double discount=(X/100)*N;
		double total=N - discount;
		System.out.println("Decrease in price : "+ discount);
		System.out.println("total : "+total);
	}

}
