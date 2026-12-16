//largest subarray sum=0
//[15,-2,2,-8,1,7,10,23]   =>5(-2,2,-8,1,7)

import java.util.*;
class largestsubarray{ 
    public int maxLen(int[] arr) {

        int n = arr.length;
        int maxLen = 0;

        for (int i = 0; i < n; i++) {

            int sum = 0;

            for (int j = i; j < n; j++) {

                sum += arr[j];

                if (sum == 0) {

                    int len = j - i + 1;

                    maxLen = Math.max(maxLen, len);
                }
            }
        }

        return maxLen;
    }
    public static void main(String[] args) {
        largestsubarray solution = new largestsubarray();
        int[] arr = {15, -2, 2, -8, 1, 7, 10, 23}; // Example input
        int result = solution.maxLen(arr);
        System.out.println(result); // Output: 5
    }
}
