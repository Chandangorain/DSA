/*
check if one array is another array's subarray or not
*/
package Arrays;
import java.util.Scanner;
class subarray {
    public boolean isSubset(int[] arr1, int[] arr2) {

        for(int i = 0; i < arr1.length; i++) {

            boolean found = false;

            for(int j = 0; j < arr2.length; j++) {

                if(arr1[i] == arr2[j]) {
                    found = true;
                    break;
                }
            }

            if(found == false) {
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int[] arr1 = new int[n1];
        for(int i=0;i<n1;i++){
            arr1[i] = sc.nextInt();
        }
        int n2 = sc.nextInt();
        int[] arr2 = new int[n2];
        for(int i=0;i<n2;i++){
            arr2[i] = sc.nextInt();
        }
        subarray obj = new subarray();
        boolean result = obj.isSubset(arr1, arr2);
        System.out.println(result);
    }
}