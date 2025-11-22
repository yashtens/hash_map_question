package hash_map;

import java.util.HashMap;
import java.util.Scanner;

public class subarray_sum_divisible_by_k {
    //  [4,5,0,-2,-3,1]
    public static void divisble(int a[],int k)
    {
        int ans=0;
        int sum=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0,1);
        for(int i=0;i<a.length;i++)
        {
            sum+=a[i];
            sum%=k;
            if(sum<0)
            {
                sum+=k;
            }
            ans+=map.getOrDefault((sum%k),0);
            map.put(sum,(map.getOrDefault(sum,0)+1));
        }
        System.out.println(ans);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
        int k=sc.nextInt();
        divisble(a,k);

    }
}
