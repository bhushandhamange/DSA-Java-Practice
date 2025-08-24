package java01.session6;

import java.util.Arrays;
import java.util.List;

public class FavouriteCelebrityAttendGala {
	List<String> list;

	public FavouriteCelebrityAttendGala(List<String> list) {
		this.list = list;
	}

	public int celebrityIndex(String celeb) {
		if (list.contains(celeb)) {
			return list.indexOf(celeb) + 1;
		} else {
			return -1;
		}
	}

	public static void main(String args[]) {
		List<String> list = Arrays.asList("Kendall Jenner", "Cardi B", "Blake Lively", "Gigi Hadid", "Simone Ashley",
				"Rihanna Fenty");
		FavouriteCelebrityAttendGala obj = new FavouriteCelebrityAttendGala(list);
		String celeb1 = "Blake Lively";
		assert obj.celebrityIndex(celeb1) == 3 : "Expect 3 for celeb = Blake Lively";
		String celeb2 = "Taylor Swift";
		assert obj.celebrityIndex(celeb2) == -1 : "Expect -1 for celeb = Taylor Swift";
		System.out.println("All test cases in main function passed");
	}
}

/*
Problem Description
This year's Met Gala was a huge success. Trump wants to know if his favorite celebrity attended the event. Given a list of names who attended and an input celebrity name, return -1 if the celebrity did not attend, else return the position of the celebrity in the list (positions start from 1 unlike the index which starts at 0).


Hint: Don’t use a for loop, use library methods such as contains() and indexOf(). This is the advantage of an arraylist over an array - inbuilt methods.


Sample Input 1
{"Kendall Jenner", "Cardi B", "Blake Lively", "Gigi Hadid", "Simone Ashley", "Rihanna Fenty"}

Taylor Swift

Sample Output 1
-1

Explanation 1
Taylor Swift did not attend the Met gala.


Sample Input 2
{"Kendall Jenner", "Cardi B", "Blake Lively", "Gigi Hadid", "Simone Ashley", "Rihanna Fenty"}

Blake Lively

Sample Output 2
3

Explanation 2
Blake Lively was the third person to come to the Met gala.
*/
