package hash_map.hashset;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class minimun_number_of_subset {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++)
        {
            System.out.print("=>");
            a[i]=sc.nextInt();
        }
      //  System.out.println(mini(a));
        thhas(a);
    }
    public static void thhas(int a[])
    {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<a.length;i++)
        {
            map.put(a[i], map.getOrDefault(a[i],0)+1);
        }
        int max=0;
        for(Integer key:map.keySet())
        {
            max=Math.max(max,map.get(key));
        }
        System.out.println(max);
    }
    public static  int mini(int a[])
    {
        int n=a.length;
        int res=0;
        boolean visited[]=new boolean[n];
        for(int i=0;i<n;i++)
        {
            if(visited[i])
            {
                continue;
            }
            res++;
            HashSet<Integer> set=new HashSet<>();
            for(int j=i;j<n;j++)
            {
                if(visited[j] || set.contains(a[j]))
                {
                    continue;
                }
                visited[j]=true;
                set.add(a[j]);
            }
            for(Integer k:set)
            {
                System.out.println(k+" ");
            }
        }
        return res;
    }
}
