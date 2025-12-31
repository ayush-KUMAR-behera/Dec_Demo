import java.util.HashSet;
import java.util.Set;

public class Duplicate {
    public static void main(String[] args) {
        //find duplicate Charachter
        String s="hello";

        Set<Character> set=new HashSet<>();

        for(int i=0;i<s.length();i++){
            if(!set.contains(s.charAt(i))){
                set.add(s.charAt(i));
            }else{
                System.out.println(s.charAt(i));
            }
        }


    }
}
