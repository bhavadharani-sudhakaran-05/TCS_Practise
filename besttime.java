import java.util.*;
public class besttime {
    public static void main (String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        int []arr = {7, 1, 5, 3, 6, 4} ;
        int min=Integer.MAX_VALUE;
        int foun=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]<min)
            {
                min=arr[i];
                foun=i;
            }
        }
        int max=0;
        while(foun<arr.length)
        {
            if(arr[foun]>max)
            {
                max=arr[foun];
            }
            foun++;
        }
        System.out.println(max);
    }
}