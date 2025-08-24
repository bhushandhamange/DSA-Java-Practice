package java01.session5;

public class CaptilizeCharactersAtIndexes {
	
	static String indexCapitalisation(String s, int[] ind) {
        StringBuilder s1 = new StringBuilder(s);
        for (int i=0; i<ind.length; i++){
            if(ind[i] < s1.length()){
                s1.setCharAt(ind[i], Character.toUpperCase(s1.charAt(ind[i])));
            }
        }       
        return s1.toString();
    }

    public static void main(String args[]) {
        String s = "learn by doing";
        int[] ind = new int[] { 0, 6, 9 };
        assert (indexCapitalisation(s, ind).equals("Learn By Doing")) : "Expect \"Learn By Doing\" for s = \"learn by doing\" and ind = [0, 6, 9]";

        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
Implement the function indexCapitalisation() that

Accepts two arguments a string s and an array of integers ind representing indices

Returns a string with all letters capitalize at the given indices in ind


Note
The values which are present in the index array but are not indices in the string should be ignored.


Hints
We can use the Character.toUpperCase(char) method to capitalize a particular letter.

We can use a StringBuilder to help create the resultant string.


Sample Input 1

> learn by doing
> 0 6 9 100

Sample Output 1

Learn By Doing

Explanation 1
Letters at indices 0, 6 and 9 are l, b and d, which have been capitalized. There is no character at index 100, so that’s ignored.
*/
