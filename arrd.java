import java.util.*;
public class arrd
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
        int min = Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            int count = 1;
            if(arr[i]!=min)
            {
            for(int j=i+1;j<n;j++)
            {
                if(arr[i]==arr[j])
                {
                    count++;
                    arr[j]=min;
                }
            }
            System.out.println(arr[i] + " " + count);
        }
    }
}
}