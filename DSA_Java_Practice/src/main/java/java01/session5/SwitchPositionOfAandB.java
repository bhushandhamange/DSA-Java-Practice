package java01.session5;

public class SwitchPositionOfAandB {
	
	static String switcheroo(String s) {
        StringBuilder s1 = new StringBuilder();
        for(int i =0 ; i<s.length(); i++){
            if(s.charAt(i) == 'a'){
                s1.append('b');
            } else if (s.charAt(i) == 'b'){
                s1.append('a');
            } else {
                s1.append(s.charAt(i));
            }
        }
        return s1.toString();
    }

    public static void main(String args[]) {
        String s = "aabacbaa";
        assert (switcheroo(s).equals("bbabcabb")) : "Expect \"bbabcabb\" for s = \"aabacbaa\"";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
Implement the function switcheroo() that

Accepts a string s as an argument that is made up of letters a, b and c

Updates the input string s by switching the position of letters a and b (change a to b and b to a).

Return the updated string s.


Hints
Use string.replace(char oldCharacter, char newCharacter) to replace one character with another.

Make sure you update the original string.

If you directly switch the first letter with the second letter, you lose track of all original occurrences of the second letter (which you needed to switch also). Think of a logic to use a placeholder character (other than a, b and c) to start with and switch it later.


Sample Input 1

> acb

Sample Output 1

bca


Sample Input 2

> aabacbaa

Sample Output 2

bbabcabb


Sample Input 3

> abaaaa

Sample Output 3

babbbb
*/
