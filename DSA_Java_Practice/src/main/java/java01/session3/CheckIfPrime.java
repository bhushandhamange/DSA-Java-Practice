package java01.session3;

public class CheckIfPrime {
	
	public static boolean checkPrime(int n) {
        if(n<=1){
            return false;
        }
        for (int i = 2; i<n/2; i++){
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }

    public static void main(String args[]) {
        int n = 3;
        assert checkPrime(n) == true : "Expect true for n = 3";
        System.out.println("All test cases in main function passed");
    }
}

/*
Problem Description
You are given a number. Check if it's a prime number and return true or false accordingly.


Hint:

A number is prime if it only has two factors, 1 and itself.

Use a loop to iterate over all numbers from 2 to n-1

Check if any of these numbers are a factor (use % operator to check for factors).

Google to understand this if you need further help.


Sample Input 1

> 3

Sample Output 1

true

Explanation 1
Factors of 3 are 1 and 3, thus its prime.


Sample Input 2

> 6

Sample Output 2

false

Explanation 2
2 and 3 are also factors of 6 (apart from 1 and 6), hence 6 is not a prime number.
*/