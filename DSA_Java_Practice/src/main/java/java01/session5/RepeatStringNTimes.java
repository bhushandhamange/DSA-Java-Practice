package java01.session5;

public class RepeatStringNTimes {
	static String stringRepeat(String s, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i =1 ; i<=n ; i++){
            sb.append(s);
        }
        return sb.toString();
    }

    public static void main(String args[]) {
        String s = "Hello";
        int n = 3;
        assert (stringRepeat(s, n).equals("HelloHelloHello")) : "Expect \"HelloHelloHello\" for s = \"Hello\" and n = 3";
        System.out.println("All test cases in main function passed");
    }
}

/*
Problem Description
Write a function that repeats the given string s exactly n number of times (n is also provided as an input to the function).

(Credit: Codewars)


Hint: Use loops and concatenation to repeat the string n times.


Sample Input 1
Hello 3

Sample Output 1
HelloHelloHello
*/