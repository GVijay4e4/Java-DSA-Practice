package problems;
import java.util.Scanner;

public class gradeMarks {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Marks of Telugu");
		double Telugu=sc.nextDouble();
		System.out.println("Marks of English");
		double English =sc.nextDouble();
		System.out.println("Marks of Maths");
		double Maths=sc.nextDouble();
		System.out.println("Marks of Science");
		double  Science=sc.nextDouble();
		System.out.println("Marks of Social");
		double Social=sc.nextDouble();
		double total=500;
		double result=((Telugu+English+Maths+Science+Social)/total)*100;
		if(result>=90) {
			System.out.println("Grade A :"+result);
		}
		else if(89>result && result>75) {
				System.out.println("Grade B : "+result);
			}
			else if(74>=result && result>=60) {
					System.out.println("Grade C : "+result);
			}
			else {
						System.out.println("Grade D : "+result);
					}
	}

}
