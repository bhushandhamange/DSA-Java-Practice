package java01.session2;

public class ClassifyInput {
	public static String trueOrFalse(boolean teaching) {
        if(teaching){
            return "Good";
        } else {
            return "Bad";
        }
    }

    public static void main(String[] args) {
        boolean teaching =true;
        assert(trueOrFalse(teaching).equals("Good")) : "Expect \"Good\" for teaching = true";
        System.out.println("All test cases in main function passed");
    }
}

/*
 * Problem Description
You are a kindergarten teacher. You want to teach your students that being truthful is a good thing and that falsehood is a bad thing.

Complete the function to return "Good" when the input is true and "Bad" when the input is false.


Hint: Write down the conditions and think about if-else to implement it.


Sample Input 1
true

Sample Output 1
Good


Sample Input 2
false

Sample Output 2
Bad
 */
