import java.util.*;
public class selectionsort
{
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no of elements:");
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the " + (i+1) + " element of the array:");
            a[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            int min=i;
            for(int j=i+1;j<n;j++)
            {
                if(a[j]<a[min])
                {
                    min=j;
                }
            }
            int t=a[min];
            a[min]=a[i];
            a[i]=t;
        }
        System.out.println("The Sorted Array:");
        System.out.print(Arrays.toString(a));
    }
}