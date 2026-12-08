import java.util.*;
public class arrdel
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements of the array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the position to delete the element:");
        int pos=sc.nextInt();
        if(pos<0||pos>n)
        {
            System.out.println("Invalid pos");
        }
        else
        {
            for(int i = pos;i<n-1;i++)
            {
                arr[i]=arr[i+1];
            }
        }
        for(int x=0;x<n-1;x++)
        {
            System.out.print(arr[x] + " ");
        }
    }
}