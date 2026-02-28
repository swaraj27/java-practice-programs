package InterviewQuestion;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FirstRepeatingChar {
    public static void main(String[] args) {
        //find first repeating char
        String str = ("throot");

        char ch[] = str.toCharArray();

        LinkedHashMap<Character,Integer> linkMap = new LinkedHashMap<>();

        for(Character c : ch){
                linkMap.put(c, linkMap.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character,Integer> entry:linkMap.entrySet()){

            if(entry.getValue() == 2){
                System.out.println("First  repeating char "+ entry.getKey() +" "+ entry.getValue());
            }
        }

        Map<Character, Long> reapeatChar = str.chars().mapToObj(s -> (char) s)
                .collect(Collectors.groupingBy(s->s, LinkedHashMap::new, Collectors.counting()));

        System.out.println("Repeated char stream "+ reapeatChar);


    }
}
