import java.util.*;
public class insertionsort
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
        for(int i=1;i<n;i++)
        {
            for(int j=i;j>0;j--)
            {
                if(a[j]<a[j-1])
                {
                    int temp = a[j];
                    a[j] = a[j-1];
                    a[j-1] = temp;
                }
                else
                {
                    continue;
                }
            }
        }
        System.out.print("Sorted List:");
        for(int elements: a)
        {
            System.out.print(elements +" ");
        }
    }
}