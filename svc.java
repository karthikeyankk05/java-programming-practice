import java.util.*;
public class svc
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String s=sc.nextLine();
            char[] arr = s.toCharArray();
            int v=0,c=0;
            for(char ch:arr)
            {
                if(ch == 'a'|| ch == 'e'|| ch == 'i' || ch == 'o' || ch == 'u'||ch == 'A'|| ch == 'E'|| ch == 'I' || ch == 'O' || ch == 'U')
                {
                    v++;
                }
                else if(Character.isLetter(ch))
                {
                    c++;
                }
            }
            System.out.println("Vowels:" +v);
            System.out.println("consonants:" +c);
        }
    }

}