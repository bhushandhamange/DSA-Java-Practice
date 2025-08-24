package java01.session5;

public class ElligibleForOffer {
	
	static String swchags(String name) {
        if(name.toUpperCase().startsWith("T")){
            return name +" is eligible";
        } else {
            return name +" is not eligible";
        }
    }

    public static void main(String args[]) {
        String name = "Taylor";
        assert (swchags(name).equals("Taylor is eligible")) : "Expect \"Taylor is eligible\" for name = \"Taylor\"";
        name = "Lucy";
        assert (swchags(name).equals("Lucy is not eligible")) : "Expect \"Lucy is eligible\" for name = \"Lucy\"";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
If your name starts with a 'T' (or 't'), today is your lucky day! The city mall is giving away free schwags to every visitor whose name starts with a 'T'(or ‘t’). Complete the given function to help the mall determine if a person with the given name is eligible for the offer.


Hint: You can use String.toUpperCase() and String.startsWith(char) for your solution

Hint: Notice the strings expected as output and return accordingly.


Sample Input 1
Taylor

Sample Output 1
Taylor is eligible

Explanation 1
Taylor starts with T, thus eligible.


Sample Input 2
Lucy

Sample Output 2
Lucy is not eligible

Explanation 2
Lucy does not start with T, thus ineligible.


Sample Input 3
timothee

Sample Output 3
timothee is eligible

Explanation 3
timothee starts with t, thus eligible.
*/
