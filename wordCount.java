/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
// This is a Java program
// word:5

import java.util.Scanner;
public class wordCount
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int c=0,i=0;
        while(i<str.length())
        {
            if(str.charAt(i)==' ') c++;
            i++;
            }
           System.out.println("Count:"+(c+1));
}

}