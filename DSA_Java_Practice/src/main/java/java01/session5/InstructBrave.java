package java01.session5;

public class InstructBrave {
	
	public static String braveAndMice(String animal) {
        if(animal.toLowerCase().equals("mouse")){
            return "Hide";
        } else {
            return "Walk";
        }
    }

    public static void main(String[] args) {
        String animal = "Dog";
        assert braveAndMice(animal).equals("Walk") : "Expect \"Walk\" for animal=\"Dog\"";
        animal = "Mouse";
        assert braveAndMice(animal).equals("Hide") : "Expect \"Hide\" for animal=\"Mouse\"";
        System.out.println("All test cases in main function passed");
    }
}

/*
Problem Description
Brave the Cat claims to be afraid of no creature! However, you know that he is secretly afraid of mice since you have seen him hide behind the nearest tree whenever a mouse comes near him during his morning walks.


Brave is out on his morning walk today as well and you have been given the animal he will encounter next. Complete the function to return "Hide" if the next animal is a mouse (case insensitive), otherwise, return "Walk".


Hint:

Use conditionals to check for conditions stated in the question.

Note that comparison should be case insensitive. So use String’s toLowerCase() method to convert to lowercase. Then use String’s equals() method to check for the string match.


Sample Input 1

> Dog

Sample Output 1

Walk

Explanation 1
As the next animal is a Dog, Brave is not afraid, so can "Walk".
*/