import java.util.*;
class panagram
{
    public static void main(String [] args)
    {
        Scanner sc = new Scanner(Systeem.in);
        System.out.println("Enter the string");
        String str = sc.nextLine();
        HashSet<character> set = new HashSet<>();
        for(int i=0;i<str.length();i++)
        {
            set.add(str.charAt(i));
        }
        if(set.size()==26)
        {
            System.out.println("Panagram");
        }
        else
        {
            System.out.println("Not Panagram");
        }
    }
}