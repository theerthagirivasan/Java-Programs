/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
// Input: 153
// Calculation: 1³ + 5³ + 3³ = 1 + 125 + 27 = 153  
// Output: Armstrong number
import java.util.*;
public class Armstrong
{
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	int c=0;
	int temp=n;
	while(n!=0){
	    c++;
	    n/=10;
	}
	n=temp;
	int sum=0;
	while(n!=0){
	    int dig=n%10;
	    sum+=Math.pow(dig,c);
	    n/=10;
	}
	if(sum==temp){
	    System.out.println("Armstrong");
	}
	else System.out.println("Nope");
	}
}