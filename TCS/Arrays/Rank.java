/*
Rank Transform of an Array
lc 1331
Input: arr = [40,10,20,30]
Output: [4,1,2,3]
*/
package Arrays;
import java.util.*;
public class Rank {
    public static int [] arrayrank(int[]arr){
        int n=arr.length;
        int[]temp=arr.clone();
        Arrays.sort(temp);
        HashMap<Integer,Integer>map=new HashMap<>();
        int rank=1;
        for(int i=0;i<n;i++){
            if(!map.containsKey(temp[i])){
                map.put(temp[i],rank);
                rank++;
            }
        }
        for(int i=0;i<n;i++){
            arr[i]=map.get(arr[i]);
        }

        return arr;
    }
    public static void main(String[]args){
        int n=sc.nextInt();
        int[]arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int[]result=arrayrank(arr);
        System.out.println(Arrays.toString(result));

    }
    
    
    
}
