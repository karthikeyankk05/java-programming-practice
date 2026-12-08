import java.util.*;
public class maxcount
{
    public static int sliding(int arr[])
    {
        int f=0;
        int m=1;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]!=arr[f])
            {
                f=i;
            }
            int l = i-f+1;

            if(l>m)
            {
                m=l;
            }
        }
        return m;
    }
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
        System.out.println(sliding(arr));
    }
}