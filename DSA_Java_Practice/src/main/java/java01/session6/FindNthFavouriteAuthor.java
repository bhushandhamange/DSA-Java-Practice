package java01.session6;

import java.util.Arrays;
import java.util.List;

public class FindNthFavouriteAuthor {

	public static String findNthFavourite(List<String> authorList, int n) {
		return authorList.get(authorList.size() - n);
	}

	public static void main(String args[]) {
		List<String> authorList = Arrays.asList("Chetan Bhagat", "Aravind Adiga", "Khushwant Singh", "Salman Rushdie",
				"Shyam Singha Roy");
		int n = 1;
		assert findNthFavourite(authorList, 1) == "Shyam Singha Roy" : "Expect Shyam Singha Roy for n = 1";
		System.out.println("All test cases in main function passed");
	}
}

/*
Problem Description
A list of Chetan's favourite authors ordered from least favourite to most favourite is given. Find the nth favourite author.


Hint: Use size() to find the length of the arraylist and get() to access the element at the given index. Note that the index starts from 0.


Sample Input 1

> ["Chetan Bhagat", ""Aravind Adiga", "Khushwant Singh", "Salman Rushdie", "Shyam Singha Roy"]

> 1

Sample Output 1

Shyam Singha Roy

Explanation 1
There are 5 authors in total and the 1st one from last (most favourite end) is Shyam Singha Roy.


Sample Input 2

> ["Chetan Bhagat", ""Aravind Adiga", "Khushwant Singh", "Salman Rushdie", "Shyam Singha Roy"]

> 5

Sample Output 2

Chetan Bhagat

Explanation 2
There are 5 authors in total and the 5th favourite or 5th one from last (most favourite end) is Chetan Bhagat.
*/