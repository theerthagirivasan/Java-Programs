/******************************************************************************

                            Online Java Compiler.
                Code, Compile, Run and Debug java program online.
Write your code in this editor and press "Run" button to execute it.

*******************************************************************************/
// This is a Java program
// word:5

import java.util.Scanner;

public class WordCountFunc {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine().trim(); 

        if (str.isEmpty()) {
            System.out.println("Word Count: 0");
        } 
        else {
            String[] words=str.split("\\s+"); 
            System.out.println("Word Count:"+words.length);
        }
    }
}
