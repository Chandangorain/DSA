/*
replace all zero with 1s

Input: N = 102003

Output: 112113

Explanation: 0s at 2nd, 4th and 5th positions are replaced with 1.

*/
package String;
import java.util.Scanner;
public class Replace {
    public static int replacezero(int n){
        StringBuilder str = new StringBuilder(String.valueOf(N));
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='0'){
                str.setCharAt(i,'1');   // set 1 in place of 0
            }
        }
        return Integer.parseInt(str.toString());
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        int N=sc.nextInt();
        System.out.println(replacezero(N));
    }
    
}
