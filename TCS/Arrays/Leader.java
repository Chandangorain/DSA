/*
Leaders in an Array

*/

import java.util.ArrayList;
import java.util.List;

public class Leader {
     public List<Integer> leaders(int[] nums) {
        int n=nums.length;
        int idx=0;
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=0;i<n;i++){
            boolen leader=true;
            for(int j=i+1;j<n;j++){
                if(nums[j]>=nums[i]){
                    leader=false;
                    brek;
                }
            }
            if(leader){
                list.add(nums[i]);
            }
        }
        return list;
    }
    
    
}
