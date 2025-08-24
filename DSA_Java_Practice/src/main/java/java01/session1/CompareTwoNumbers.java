package java01.session1;

public class CompareTwoNumbers {
	public static void main(String args[]) {
        assert (isLessThan(1, 9) == true) : "Expect true for a = 1, b = 9";
        System.out.println("All test cases in main function passed");

    }

    public static boolean isLessThan(int a, int b){
      if(a<b){
        return true;
      }else{
        return false;
      }
    }
}

/*
 * Problem Description
You need to create a static method named isLessThan(), which will take two integer values as input and return true if the first integer is less than the second. Else, it returns false.


Hint: Note that the method is completely missing. It needs to be created by you. Refer to the previous problems, if needed, to understand how to do this.

Hint: The return type has to be a boolean.


Sample Input 1
1, 9

Sample Output 1
true

Explanation 1
1 is less than 9, so true
 */
