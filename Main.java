/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/


import java.util.Scanner;
public class vowelsConson
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        int v=0,c=0;
        for(int i=0;i<str.length();i++){
            char ch=str.toLowercase(str.charAt(i));
            if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'){
                v++;
            }
            else c++;
        
    }
    System.out.println("Vowels:"+v);
    System.out.println("Consonants:"+c);
}

}