/*import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

       
        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
         System.out.println("Even nos " + n + ":");
    }
}
*/
import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	    int n=4;
	    int m=5;
	    for(int i=1;i<=n;i++){
	        for(int j=1;j<=m;j++){
	        if(i==1 || j==1 || i==n || j==m){
	            System.out.print("*");
	        }
	        else{
	            System.out.print(" ");
	        }
	        }
	    
	        System.out.println();
	    }
	    
	        
	        
}
}
