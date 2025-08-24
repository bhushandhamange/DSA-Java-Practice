package java01.session5;

public class ReverseTheWords {
	static String reverseWords(String string) {
        StringBuilder sb = new StringBuilder();
        for(int i = string.length()-1; i >= 0; i--){
            sb.append(string.charAt(i));
        }
        return sb.toString();
    }

    public static void main(String args[]) {
        String string = "Cat";
        assert (reverseWords(string).equals("taC")) : "Expect \"taC\" for string = \"Cat\"";
        string = "cart";
        assert (reverseWords(string).equals("trac")) : "Expect \"trac\" for string = \"cart\"";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
Write a function to reverse the string passed as input.


Hint: Use the StringBuilder.reverse() method.


Sample Input 1

> Cat

Sample Output 1

taC

Sample Input 2

> cart

Sample Output 2

trac
*/
