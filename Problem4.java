// Problem 4:
// Given a list of integers, count how many numbers are divisible by each number from 1 to 9.
//  Example Input:
// [1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30]
//  Example Output:
// {1=11, 2=8, 3=4, 4=2, 5=3, 6=2, 7=0, 8=2, 9=1}
import java.util.*;

public class Problem4 {
    public static void main(String[] args) {
        int[] nums = {1, 2, 8, 9, 12, 46, 76, 82, 15, 20, 30};

        
        Map<Integer, Integer> divisibleCount = new HashMap<>();
        for (int i = 1; i <= 9; i++) {
            divisibleCount.put(i, 0);
        }

        
        for (int num : nums) {
            for (int i = 1; i <= 9; i++) {
                if (num % i == 0) {
                    divisibleCount.put(i, divisibleCount.get(i) + 1);
                }
            }
        }

        System.out.println(divisibleCount);
    }
}
