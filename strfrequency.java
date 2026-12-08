import java.util.*;
public class strfrequency
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("Enter a String:");
            String s=sc.nextLine();
            int[] ch=new int[10000];
            for(int i=0;i<s.length();i++)
            {
                ch[s.charAt(i)]++;
            }
            for(int i=0;i<s.length();i++)
            {
                if(ch[s.charAt(i)]!=0)
                {
                    System.out.println(s.charAt(i) + " -> " +ch[s.charAt(i)]);
                    ch[s.charAt(i)]=0;
                }
            }
        }
    }
}
