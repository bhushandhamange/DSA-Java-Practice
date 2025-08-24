package java01.session1;

public class CheckDescending {
	public static boolean isDescending(int a, int b, int c) {
        if((a>b) && (b>c)){
            return true;
        } else{
            return false;
        }
    }

    public static void main(String args[]) {
        assert (isDescending(10, 9, 7) == true) : "Expect true for a = 10, b = 9, c == 7";
        System.out.println("All test cases in main function passed");

    }
}

/*
 * Problem Description
Implenent the function isDescending() that

Accepts three integer arguments a, b and c

Returns a boolean

true, only if the first number a is greater than the second number b AND the second number b is greater than the third number c

false, otherwise


Hints** **
Use a combination of comparison operator and logical operator.
 */
