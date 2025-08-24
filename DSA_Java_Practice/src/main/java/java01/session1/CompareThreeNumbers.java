package java01.session1;

public class CompareThreeNumbers {

	public static boolean compareNumbers(int a, int b, int c) {
        if((a==b) || (b==c)){
            return true;
        } else {
            return false;
        }
    }

    public static void main(String args[]) {
        assert (compareNumbers(10, 99, 99) == true) : "Expect true for a = 10, b = 99, c == 99";
        System.out.println("All test cases in main function passed");

    }
}

/*
 * Problem Description
Implement the function compareNumbers() that

Accepts three integer arguments a, b and c

Returns a boolean

true, if the first number a is equal to the second number b

true, if the second number b is equal to the third number c

false, otherwise


Hints
Use a combination of comparison operator and logical operator.
 */
