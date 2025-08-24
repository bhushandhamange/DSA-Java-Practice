package java01.session6;

import java.util.ArrayList;
import java.util.Arrays;

public class ChangeThePassword {

	public static ArrayList<String> changePassword(ArrayList<String> list) {
		int size = list.size();
		String item1 = list.get(0);
		// System.out.println(item1);
		list.remove(0);
		list.add(size - 1, item1);
		return list;
	}

	public static void main(String args[]) {
		ArrayList<String> inputList = new ArrayList<String>(
				Arrays.asList("Dilligrout", "Baubles", "Caput Draconis", "Pig Snout", "Wattlebird", "Banana Fritters"));

		ArrayList<String> changedOnce = new ArrayList<String>(
				Arrays.asList("Baubles", "Caput Draconis", "Pig Snout", "Wattlebird", "Banana Fritters", "Dilligrout"));
		ArrayList<String> changedTwice = new ArrayList<String>(
				Arrays.asList("Caput Draconis", "Pig Snout", "Wattlebird", "Banana Fritters", "Dilligrout", "Baubles"));

		assert changedOnce.equals(changePassword(inputList))
				: "Expect [\"Baubles\", \"Caput Draconis\", \"Pig Snout\", \"Wattlebird\", \"Banana Fritters\", \"Dilligrout\"]";
		assert changedTwice.equals(changePassword(inputList))
				: "Expect [\"Caput Draconis\", \"Pig Snout\", \"Wattlebird\", \"Banana Fritters\", \"Dilligrout\", \"Baubles\"]";

		System.out.println("All test cases in main function passed");
	}
}

/*
Problem Description
The password of the Gryffindor common room keeps changing frequently. A list of passwords is maintained with the passwords being used on a round robin basis. The first one in the list being the current one and the last one is the password that was previously used. When it's time for a change, remove the current password from the beginning of the list and add it to the end of the list, return the updated password list.


Hint:

Use remove() to remove an element at a particular index and add() to add an element to the end of the arraylist.

Sample Input 1

> ["Dilligrout", "Baubles", "Caput Draconis", "Pig Snout", "Wattlebird", "Banana Fritters"]

> changePassword()

> changePassword()

Sample Output 1

["Baubles", "Caput Draconis", "Pig Snout", "Wattlebird", "Banana Fritters", "Dilligrout"]

["Caput Draconis", "Pig Snout", "Wattlebird", "Banana Fritters", "Dilligrout", "Baubles"]

Explanation 1
The password change method is called twice. Thus dilligrout and baubles are moved to last in their turn.
*/