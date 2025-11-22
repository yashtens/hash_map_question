package hash_map;
import java.util.*;
public class group_anagram {
    public String sorted(String s)
    {
        char ch[]=s.toCharArray();
        Arrays.sort(ch);
        String g=new String(ch);
        return g;
    }
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> answer=new ArrayList<>();
        HashMap<String,List<String>> map=new HashMap<>();
        for(int i=0;i<strs.length;i++)
        {
                String code=strs[i];
                String sort=sorted(code);
                if(map.containsKey(sort))
                {
                    map.get(sort).add(strs[i]);
                }
                else {
                    List<String> arr=new ArrayList<>();
                    arr.add(strs[i]);
                    map.put(sort,new ArrayList<>(arr));
                }

        }
        for(String key:map.keySet())
        {
            List<String> curr=map.get(key);
            answer.add(curr);
        }
        return answer;
    }
    public void gram(String s[])
    {
        List<List<String>> a=groupAnagrams(s);
        System.out.println(a);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size:");
        int n=sc.nextInt();
        String s[]=new String[n];
        for(int i=0;i<n;i++)
        {
            System.out.println("Enter the String:");
            s[i]=sc.nextLine();
        }
        group_anagram j=new group_anagram();
        j.gram(s);

    }
}
