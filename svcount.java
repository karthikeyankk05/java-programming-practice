import java.util.*;
public class svcount
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String s=sc.nextLine();
            String vow = "aeiouAEIOU";
            int freq[] = new int[10];
            for(int i=0;i<s.length();i++)
            {
                char c = s.charAt(i);
                int index = vow.indexOf(c);
                if(index!=-1)
                {
                    freq[index]++;
                }
            }
            for(int i=0;i<s.length() ;i++)
            {
                char c = s.charAt(i);
                int index = vow.indexOf(c);
                if(index!=1 && freq[index]!=0)
                {
                    System.out.println(c + " " + freq[index]);
                    freq[index]=0;
                }
            }
        }
    }
}