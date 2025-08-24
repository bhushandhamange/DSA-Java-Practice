package java01.session6;

import java.util.HashSet;
import java.util.Set;

public class CheckIfIsogram {

	public static boolean isogram(String s) {
		  Set<Character> set1 = new HashSet<Character>();

    for (int i = 0; i < s.toCharArray().length; i++) {
      set1.add(s.toCharArray()[i]);
    }

    if (set1.size() == s.length()) {
      return true;
    } else {
      return false;
    }
	  }

  public static void main(String args[]) {

    assert (isogram("aba") == false) : "Expect false for s = \"aba\"" ;
    System.out.println("All test cases in main function passed");

  }
}

/*
Problem Description
An isogram is a string that has no repeating character. Return true if the given string is an isogram, and false otherwise.


Hint: Use a loop to iterate through the String and use a HashSet to keep track of characters seen so far.

Hint: If a character is already present in the set, it's not an isogram.


Sample Input 1
"aba"

Sample Output 1
false

Explanation 1
‘a’ occurs twice, all characters aren't unique, so it's not an isogram.


Sample Input 2
"sladibqpo"

Sample Output 2
true

Explanation 2
None of the characters occur more than once, all characters are unique, so it's an isogram.
*/