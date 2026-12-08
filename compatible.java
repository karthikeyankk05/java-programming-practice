import java.util.*;
public class compatible{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int[] arr1 = new int[n1];
        int[] arr2 = new int[n2];
       if(n1==n2){
        for(int i=0;i<n1;i++){
            arr1[i] = sc.nextInt();
        }
        for(int i=0;i<n2;i++){
            arr2[i] = sc.nextInt();
        }
        int i=0;
        boolean found = false;
        while( i<n1){
            if(arr1[i]<arr2[i]){
                System.out.println("Not compatible");
                found = true;
                break;
            }
            i++;
        }
        if(found==false) System.out.println("Compatible");


       }    }
}