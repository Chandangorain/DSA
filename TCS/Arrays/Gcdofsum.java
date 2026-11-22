/*
lc 3658
gcd of oddsum evensum

Input: n = 4

Output: 4

Explanation:

Sum of the first 4 odd numbers sumOdd = 1 + 3 + 5 + 7 = 16
Sum of the first 4 even numbers sumEven = 2 + 4 + 6 + 8 = 20
Hence, GCD(sumOdd, sumEven) = GCD(16, 20) = 4.
*/

package Arrays;
import java.util.*;
public class Gcdofsum {
    public static int gcdOfOddEvenSums(int n) {
        int oddsum=0;
        int evensum=0;
        for(int i=1;i<=n;i++){
            oddsum+=(2*i-1);
            evensum+=(2*i);
        }
        int gcd=1;
        int min=Math.min(oddsum,evensum);
        for(int i=min;i>=1;i--){
            if(oddsum % i==0 && evensum % i==0){
                gcd=i;
                break;
            }
        }
        return gcd;
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int result=gcdOfOddEvenSums(n);
        System.out.println("GCD of odd and even sums for n="+n+" is: "+result);
    }
    
}
