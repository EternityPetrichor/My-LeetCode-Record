package Hot100.DP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class T763 {
    public static void main(String[] args) {
        System.out.println(partitionLabels("ababcbacadefegdehijhklij"));
    }

    public static List<Integer> partitionLabels(String s) {
        Map<Character, Integer> endmap = new HashMap<>();
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            endmap.put(chars[i], i);
        }
        List<Integer> result = new ArrayList<>();

        int start = 0;
        int end = 0;
        for (int i = 0; i < chars.length; i++) {
            end = Math.max(end, endmap.get(chars[i]));
            if (i == end) {
                result.add(end - start + 1);
                start = end + 1;
            }
        }
        
        

        return result;
    }
}
