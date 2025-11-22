package hash_map;

import java.util.HashMap;
import java.util.Scanner;

public class frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a[]=new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("=>"+" ");
            a[i]=sc.nextInt();
        }
        HashMap<Integer, Integer> m = new HashMap<>();
        for(int i=0;i<n;i++)
        {
            if(m.containsKey(a[i])==true)
            {
                m.put(a[i],m.get(a[i])+1);
            }
            else{
                m.put(a[i],1);
            }

        }
        for(Integer key: m.keySet())
        {
            if(m.get(key)>1)
            {
                System.out.print(key+" ");
            }
        }
        System.out.println();
        for(Integer key:m.keySet())
        {
            System.out.println(key+" -> "+m.get(key)+"  ");
        }

    }
}
