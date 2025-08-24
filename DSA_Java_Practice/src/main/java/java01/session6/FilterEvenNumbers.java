package java01.session6;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class FilterEvenNumbers {
	
	public static List<Integer> filterEven(List<Integer> inputList) {
		List<Integer> indexTobeRemoved = new ArrayList<Integer>();
        for (int i = 0; i < inputList.size(); i++) {
            if (inputList.get(i) % 2 == 0) {
                //System.out.println(inputList.get(i));            
                indexTobeRemoved.add(i);
            }
        }
        int j=0;
        for(Integer i : indexTobeRemoved) {
        	inputList.remove(i-j);
        	j++;
        }
        
        return inputList;
    }

    public static void main(String args[]) {
        List<Integer> inputList = new LinkedList<>(Arrays.asList(1, 2, 6, 7, 9, 10));
        List<Integer> expectedOutputList = new LinkedList<>(Arrays.asList(1, 7, 9));
        assert filterEven(inputList).equals(expectedOutputList) : "Expect [1,7,9] from [1,2,6,7,9,10]";
        System.out.println("All test cases in main function passed");

    }
}

/*
 Problem Description
Kiran likes odd numbers. So he wrote a function which takes a list of integers and returns a list containing only the odd numbers from the original list. The order of elements in the returned list should be the same as in the input list. But the function isn’t working as intended. Fix the error.


Hint: Use print statements to analyse the current implementation.

Hint: Understand how the remove() method works and see if the current logic is right. Figure out the issue with the numbers being skipped and fix it.


Sample Input 1
[1,2,6,7,9,10]

Sample Output 1
[1,7,9]

Explanation 1
All even numbers are filtered out and only the odd numbers are retained in the output.
*/
