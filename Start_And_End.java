import java.util.*;
class Start_And_End{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char[] str = sc.next().toCharArray();
        int n = str.length;
        int count = 0;
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<n; i++){
            map.putIfAbsent(str[i],0);
            map.compute(str[i], (k,v) -> v + 1);
        }
        for(Map.Entry<Character, Integer>e : map.entrySet()) {int N = e.getValue(); count+= N-1;}
        System.out.println(count);
    }
}