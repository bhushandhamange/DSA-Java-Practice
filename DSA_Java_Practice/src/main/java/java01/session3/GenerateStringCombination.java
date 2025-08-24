package java01.session3;

import java.util.Arrays;

public class GenerateStringCombination {
	
	public static String[] combineAllStrings(String[] s1, String[] s2) {
        int length = s1.length * s2.length;
        String[] pattern = new String[length];
        int k = 0;
        
        for (int i = 0 ; i < s1.length ; i++){
            for (int j = 0; j < s2.length; j++){
                pattern[k] = s1[i] + s2[j];
                k++;
            }
        }
        return pattern;
    }

    public static void main(String args[]) {

        String input1[] = {"a", "c", "e"};
        String input2[] = {"b", "d", "f"};
        String output[] = {"ab", "ad", "af", "cb", "cd", "cf", "eb", "ed", "ef"};
        assert Arrays.equals(combineAllStrings(input1, input2), output) : "Expect [\"ab\", \"ad\", \"af\", \"cb\", \"cd\", \"cf\", \"eb\", \"ed\", \"ef\"] for input1 = [\"a\", \"c\", \"e\"] and input2 = [\"b\", \"d\", \"f\"]";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
You are given two arrays of strings. Generate a new string array where you combine each string from the first array with each string from the second array.


Hint: Use nested loops to iterate through the two given arrays and generate the combinations.

Hint: Initialize an output array and keep adding the combined strings in it. Finally, return this array.


Sample Input 1
["a", "c", "e"]

["b", "d", "f"]

Sample Output 1
["ab", "ad", "af", "cb", "cd", "cf", "eb", "ed", "ef"]

Explanation 1
We get "ab", "ad", "af" by combining a with b, d and f. Similarly all other elements are combined.
*/