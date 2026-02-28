package InterviewQuestion;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateElement {
    public static void main(String[] args) {

        int arr[] = {1, 2, 3, 2, 4, 3, 5};
        Arrays.sort(arr); // [1,2,2,3,3,4,5]

        List<Integer> list = new ArrayList<>();
        for(int i = 0; i< arr.length - 1; i++){
            if(arr[i] == arr[i+1] && !list.contains(arr[i])){
                list.add(arr[i]);
            }
        }
        list.forEach(System.out::println);

        //using stream api
        List<Integer> duplicateNum = Arrays.stream(arr)
                .boxed()
                .collect(Collectors.groupingBy(s -> s, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println("Using stream api "+ duplicateNum);

    }
}
