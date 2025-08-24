package java01.session6;

import java.util.HashMap;
import java.util.Map;

public class FrequencyOfModeOfArray {

	static int modeFrequency(int[] arr) {
        Map<Integer, Integer> modeMap = new HashMap<>();
        modeMap.put(arr[0], 1);
        
        for (int i=1; i<arr.length; i++) {
        	if(modeMap.containsKey(arr[i])) {
        		modeMap.put(arr[i], modeMap.get(arr[i])+1);
        	} else {
        		modeMap.put(arr[i], 1);
        	}
        }
        int mode = 0;
        for (Integer key : modeMap.keySet()) {
        	if (modeMap.get(key) > mode) {
        		mode = modeMap.get(key);
        	}
        }
        return mode;
    }

    public static void main(String args[]) {
        int[] arr = { 3, 3, 3, 3, 1 };
        assert (modeFrequency(arr) == 4) : "Expect 4 for arr = { 3, 3, 3, 3, 1 }";
        System.out.println("All test cases in main function passed");
    }
}

/*
 Problem Description
Given an array, return the frequency of the mode of the array. (Note: The mode of an array is the element which occurs the maximum number of times in the array).


Hint: Iterate using a loop and maintain a hashmap with element as key and number of occurrences as its value.

Hint: Use map.get() or map.getOrDefault() to access the elements, and map.put() or map.putIfAbsent() to insert elements into the map.

Hint: Iterate over the map and find the element with the largest number of occurrences and return that number of occurrences.


Sample Input 1
1 1 3 2

Sample Output 1
2

Explanation 1
1 occurs 2 times while other elements occur only once. Thus 1 has the highest frequency.
*/
