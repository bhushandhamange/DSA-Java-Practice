package java01.session2;

public class MakeNumberNegative {
	public static int negativeNumbers(int number) {
        if (number > 0){
            return number - 2*number;
        } else {
            return number;
        }      
    }

    public static void main(String[] args) {
        int number = 5;
        assert negativeNumbers(number)==-5 : "Expect -5 for number = 5";
        number = -3;
        assert negativeNumbers(number)==-3 : "Expect -3 for number = -3";
        System.out.println("All test cases in main function passed");
    }
}

/*
 * Problem Description
Abyss loves negative numbers, so he converts any number given to him to its negative form (unless it's already non-positive, in which case he leaves it unchanged).

Right now, Abyss is doing his homework, but he wants to play with his numbers immediately after he completes it. So, he wants you to write a function that will convert numbers for him while he is busy.


Hint:Write down the conditionals involved and try to use if-else.


Sample Input 1
5

Sample Output 1
-5

Explanation 1
As input = 5 is positive, we negate it and the output = -5


Sample Input 2
-3

Sample Output 2
-3

Explanation 2
As input = -3 is negative, we don’t perform any additional operation on it
 */
