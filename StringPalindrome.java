/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
import java.util.Scanner;
public class StringPalindrome
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String rev="";
		int i=str.length()-1;
		while(i>=0){
		    rev+=str.charAt(i);
		    i--;
		}
		if(rev==str)System.out.print("String Palindrome");
		else System.out.print("it is not a String palindrome");
	}
}