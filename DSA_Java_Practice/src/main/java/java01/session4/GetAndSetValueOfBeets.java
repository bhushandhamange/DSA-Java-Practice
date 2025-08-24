package java01.session4;

public class GetAndSetValueOfBeets {
	
	public int beets;

    public GetAndSetValueOfBeets() {
        this.beets = 0;
    }

    public int GetBeets() {
        return beets;
    }

    public void SetBeets(int beets) {
        this.beets = beets;
    }

    public static void main(String args[]) {
    	GetAndSetValueOfBeets ob = new GetAndSetValueOfBeets();
        ob.SetBeets(21);
        assert ob.GetBeets() == 21 : "Setting beets = 21 then Getting beets";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
Implement GetBeets() and SetBeets(int beets) methods bodies in the class Solution.

The class has an integer member beets.

GetBeets() should return the value of beets.

SetBeets() should set the value of beets.


Hint:

This is effectively writing a getter method and a setter method for an attribute in a class.

Check the input parameter and return values for these two methods and understand what the methods need to do.


Sample Input 1

> 100

Sample Output 1

100

Explanation 1
We set the value of beets = 100 using SetBeets() and when getBeets() is invoked, the value of beets (which is 100 in this case) is returned.
*/