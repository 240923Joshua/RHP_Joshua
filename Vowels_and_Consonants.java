import java.util.*;
class Vowels_and_Consonants{
    public static boolean vowel(char A){
        char a = Character.toLowerCase(A);
        if(Character.isLetter(a)){ 
            char[] lis = new char[]{'a','e','i','o','u'};
            for(char ch : lis) if(ch == a) return true;
        }
        return false;
    }
    public static boolean consonent(char A){
        char a = Character.toLowerCase(A);
        if(Character.isLetter(a) && !vowel(a)) return true;
        return false;
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        char[] str = sc.next().toCharArray();
        int ccount =0;
        int vcount =0;
        int max =0;
        for(int i=0; i<str.length; i++){
            if(vowel(str[i])) vcount++;
            else if(consonent(str[i])) ccount++;
            if(ccount == vcount) max = Math.max(max, i+1);
        }
        ccount =0;
        vcount =0;
        for(int i=str.length -1; i>=0; i--){
            if(vowel(str[i])) vcount++;
            else if(consonent(str[i])) ccount++;
            if(ccount == vcount) max = Math.max(str.length - i, max);
        }
        System.out.println(max);

    }
}