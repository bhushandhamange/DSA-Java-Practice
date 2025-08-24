package java01.session6;

import java.util.HashMap;
import java.util.Map;

public class ImplementDictionary {

Map<String, String> dictionary;
	
	public ImplementDictionary() { // constructor
        dictionary = new HashMap<String, String>();
    }

    public void addWord(String key, String value) {
        dictionary.put(key, value);
    }

    public String lookUp(String key) {
        if(dictionary.containsKey(key)){
            return dictionary.get(key);
        } else {
            return "No entry found for "+ key;
        }
    }

    public static void main(String args[]) {

    	ImplementDictionary dict = new ImplementDictionary();
        dict.addWord("Mango", "A yellow colored fruit");
        assert (dict.lookUp("Mango").equals("A yellow colored fruit")) : "Expect \"A yellow colored fruit\" when looking up \"Mango\"";
        assert (dict.lookUp("Kiwi").equals("No entry found for Kiwi")) : "Expect \"No entry found for Kiwi\" when looking up \"Kiwi\"";

        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
You keep forgetting the meaning of words that are rarely encountered and you can't carry a dictionary everywhere. So, you have decided to code a dictionary of your own in which you'll store the meaning of newly encountered words and look them up later when needed. Complete the given class to support the addWord() and lookUp() methods.

Note: We would need to store/persist the meanings in a data structure and look up meanings while testing. See the provided main function code to get an idea of how your code is going to be tested.


Hint: Key value pair is involved, use a hashmap. Initialize the hashmap as a class attribute so that all class methods can invoke it.

Hint: map.put(key, value) is used to insert key value pairs into the map. map.containsKey() and map.get() or map.getOrDefault() can be used to access elements in map.


Sample Input 1
addWord ("Mango", “A yellow coloured fruit”)

lookUp ("Mango")

lookUp ("Kiwi")

Sample Output 1
A yellow coloured fruit

No entry found for Kiwi

Explanation 1
With addWord(), key = "mango" and value = “A yellow coloured fruit” pair is added to the dictionary. When “Mango” is looked up, we get the meaning “A yellow coloured fruit” as the output.

When "Kiwi" is looked up, the output is “No entry found fo Kiwi'' since we haven’t added its meaning to the dictionary.
*/