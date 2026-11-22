/*
lc 2848
points that intersect with cars
Input: nums = [[3,6],[1,5],[4,7]]
Output: 7
Explanation: All the points from 1 to 7 intersect at least one car, therefore the answer would be 7.
hint : unique cars , not repititive --> use hashset / hashmap
*/
package Arrays;

import java.util.HashMap;
import java.util.List;

public class Cars {
    public static int numberOfPoints(List<List<Integer>> nums) {
        HashMap<Integer,Integer>map=new HashMap<>();
        for(int i=0;i<nums.size();i++){
            int start=nums.get(i).get(0);
            int end=nums.get(i).get(1);
            for(int j=start;j<=end;j++){
                map.put(j,map.getOrDefault(j,0)+1);
            }
        }
        return map.size();
    }
    public static void main(String[] args) {
        List<List<Integer>> nums = List.of(
            List.of(3, 6),
            List.of(1, 5),
            List.of(4, 7)
        );
        int result = numberOfPoints(nums);
        System.out.println("Number of points that intersect with cars: " + result);
    }
    
}
