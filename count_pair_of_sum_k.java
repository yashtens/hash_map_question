package hash_map;

import java.util.HashMap;
import java.util.Scanner;

public class count_pair_of_sum_k {
    //  1  5  7  1  k=6
    public void find_pair(int arr[],int k)
    {
        int res=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>k)
            {
                continue;
            }
            else{
                int sec_lar=k-arr[i];
                res+=map.getOrDefault(sec_lar,0);
                map.put(arr[i],map.getOrDefault(arr[i],0)+1);
            }
        }
        System.out.println(res);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>"+" ");
            a[i]=sc.nextInt();
        }
        System.out.println("Enter the Value of the k:");
        int k=sc.nextInt();
        count_pair_of_sum_k a1=new count_pair_of_sum_k();
        a1.find_pair(a,k);

    }
}
