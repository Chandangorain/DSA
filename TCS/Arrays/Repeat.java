/* 
find repeating and missing element in array 
Input: nums = [3, 5, 4, 1, 1]
Output: [1, 2]
Explanation:
1 appears two times in the array and 2 is missing from nums

*/
package Arrays;
import java.util.*;
public class Repeat
{
    public static int[] findnumber(int[]nums){
        int n=nums.length;
        int repeat =-1;
        int missing =-1;
        for(int i=1;i<=n;i++){
            int count=0;
            for(int j=0;j<n;j++){
                if(nums[j]==i){
                    count++; 
                }
                
            }
            if(count==2){
                repeat=i;
            }
            if(count==0){
                missing=i;
            }
        }
        return new int[]{repeat, missing};
        
    }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[]nums=new int[n];
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(findnumber(nums)));
	}
}