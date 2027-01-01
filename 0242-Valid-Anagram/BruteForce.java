import java.util.*;

class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()){
            return false;
        }
        ArrayList <Character> a = new ArrayList<>();
        for (int i = 0; i < s.length(); i++){
            a.add(s.charAt(i));
        }
        for (int j = 0; j < t.length(); j++){
            a.remove(Character.valueOf(t.charAt(j)));
        }
        if (a.isEmpty()){
            return true;
        }
        else{
            return false;
        }
    }
}