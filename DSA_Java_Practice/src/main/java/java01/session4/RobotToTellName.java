package java01.session4;

public class RobotToTellName {

	public String firstName;
	public String lastName;
	public String fullName;

	public RobotToTellName(String first, String last) { // Constructor
	        this.firstName = first;
	        this.lastName = last;
	        this.fullName = first +" "+ last;
	    }

	public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getFullName() {
		return fullName;
	}

	public static void main(String args[]) {
		RobotToTellName robot = new RobotToTellName("Wall", "E");
		assert (robot.getFirstName().equals("Wall")) : "Expect first name = \"Wall\" for name = \"Wall E\" ";
		assert (robot.getLastName().equals("E")) : "Expect last name = \"E\" for name = \"Wall E\" ";
		assert (robot.getFullName().equals("Wall E")) : "Expect full name = \"Wall E\" for name = \"Wall E\" ";
		System.out.println("All test cases in main function passed");

	}
}

/*
 Problem Description
You are tired of everyone asking what your robot's name is! So, you upgrade the robot to tell its first name, last name, and full name by itself after it's configured.
Below is an example of how the robot works - If the name of the robot is "Wall E", then calling the function getFirstName() should make the robot return "Wall", getLastName() should make it return "E" and getFullName() should make it return "Wall E".
You already have the code that you wrote for this feature but it's not working as expected, correct it :)


Hint: this keyword refers to a current object in a method or constructor. Use it to initialize the class attributes in the constructor.

Hint: Check the methods being invoked in main, create them if they are missing.


Sample Input 1
"Wall", “E”

Sample Output 1
Wall

E

Wall E

Explanation 1
The robot’s first name is "Wall", last name is “E” and full name is “Wall E”
*/
