package hash_map;

import java.util.HashMap;
import java.util.Scanner;

public class creation {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        HashMap<Integer,Integer> m=new HashMap<>();
        for(int i=0;i<n;i++)
        {
            int x=sc.nextInt();
            if(m.containsKey(x)==true)
            {
                m.put(x,m.get(x)+1);
            }
            else{
                m.put(x,1);
            }

        }
        for(Integer key:m.keySet())
        {
            if(m.get(key)>1) {
                System.out.println(key + " -> " + m.get(key));
            }
        }
    }
}
