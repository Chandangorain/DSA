/* sorting by frequency

Input: arr = [1, 2, 3, 2, 4, 3, 1, 2]

Output: [2, 2, 2, 1, 1, 3, 3, 4]
*/

package Sorting;
import java.util.*;
public class Sortbyfreq {

    public static int[] frequencySort(int[] arr) {

        int n = arr.length;

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int i = 0; i < n; i++) {
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
        }

        // Sort using nested loops
        for (int i = 0; i < n; i++) {

            for (int j = i + 1; j < n; j++) {

                if (map.get(arr[i]) < map.get(arr[j])) {

                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;

                }
                else if (map.get(arr[i]).equals(map.get(arr[j]))
                        && arr[i] > arr[j]) {

                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 2, 4, 3, 1, 2};

        System.out.println(Arrays.toString(frequencySort(arr)));
    }
}

    

