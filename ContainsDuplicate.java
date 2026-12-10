package arrays;

import java.util.HashSet;
import java.util.Set;

import static java.lang.System.out;

public class ContainsDuplicate {
    static boolean findDuplicate(int[] arr) {
        Set<Integer> unique  = new HashSet<>();
        for(int i : arr) {
            unique.add(i);
        }
        return unique.size() == arr.length ;
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,5,4};
        boolean isDuplicate = findDuplicate(arr);
        out.println(!isDuplicate);
    }
}
