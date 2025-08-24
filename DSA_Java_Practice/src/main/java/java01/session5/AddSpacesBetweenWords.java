package java01.session5;

public class AddSpacesBetweenWords {
	
	public static String addSpaces(String words[]) {
        if(words != null){
            return String.join(" ", words);
        } else {
            return null;
        }
        
    }

    public static void main(String args[]) {
        String[] arr = { "Hello", "World" };
        assert addSpaces(arr).equals("Hello World") : "Expect \"Hello world\" for words = {Hello, World}";
        arr = new String[0];
        assert addSpaces(arr).equals("") : "Expect \"\" for input = [] or input = new String[0]";
        System.out.println("All test cases in main function passed");
    }
}

/*
Problem Description
You are given an array of words.

You need to create a sentence by adding these words together in sequence with a space between each word and return the sentence.

There should not be any extra spaces at the beginning or the end of the sentence.

If the array of words is null, return null and if the array is empty return empty string.


Hint:

Use StringBuilder to concatenate the words. Convert the result to String and return.

Note that there should be no space before the first word and after the last word, think of the loop logic keeping this in mind.

Checking for null can be done using words == null comparison. Checking for an empty array can be done using the .length.

Note:

null indicates that the array has no memory allocated, while array length of 0 indicates that the array has no elements populated.

Sample Input 1

> ["Hello","World"]

Sample Output 1

Hello World

Explanation 1
Words combined in the same order, separated by spaces, to form a String.


Sample Input 2

> null

Sample Output 2

null

Explanation 2
Array is null, so output is null.


Sample Input 3
Empty array ie String a[] = new String[0];

Sample Output 3

""  =>  empty string

Explanation 3
As array is empty, output is an empty string.
*/