import java.util.*;
public class arrin
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n+1];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the position to insert the element:");
        int pos=sc.nextInt();
        System.out.println("Enter the element to insert:");
        int val=sc.nextInt();
        if(pos<0||pos>n)
        {
            System.out.println("Invalid pos");
        }
        else
        {
            for(int i = n;i>pos;i--)
            {
                arr[i]=arr[i-1];
            }
            arr[pos]=val;
        }
        for(int x: arr)
        {
            System.out.print(x + " ");
        }
    }
}