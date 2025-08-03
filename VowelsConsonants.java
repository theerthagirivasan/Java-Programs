import java.util.Scanner;
public class VowelsConsonants {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string:");
        String str=sc.nextLine().toLowerCase();
	int vo=0, con=0;
	for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
		if (Character.isLetter(ch)) {
                	if (ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'|| ch == 'u')
                    		vo++;
                else
                    con++;
            }
        }

        System.out.println("Vowels: " +vo);
        System.out.println("Consonants: " +con);
    }
}
