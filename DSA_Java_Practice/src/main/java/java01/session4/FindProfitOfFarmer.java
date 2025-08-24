package java01.session4;

public class FindProfitOfFarmer {
	
	int numberOfBeetsSold;
    int costPricePerBeet;
    int sellingPricePerBeet;

    public FindProfitOfFarmer(int numberOfBeetsSold, int costPricePerBeet, int sellingPricePerBeet){
        this.numberOfBeetsSold = numberOfBeetsSold;
        this.costPricePerBeet = costPricePerBeet;
        this.sellingPricePerBeet = sellingPricePerBeet;
    }

    public int Profit(){
        int profit = (sellingPricePerBeet - costPricePerBeet) * numberOfBeetsSold;
        return profit;
    }

    public static void main(String args[]) {
        int numberOfBeetsSold = 2;
        int costPricePerBeet = 3;
        int sellingPricePerBeet = 4;
        FindProfitOfFarmer obj = new FindProfitOfFarmer(numberOfBeetsSold, costPricePerBeet, sellingPricePerBeet);
        assert obj.Profit() == 2 : "Expect 2 for (2,3,4)";
        System.out.println("All test cases in main function passed");
    }
}

/*
Problem Description
Complete the class Solution, by

Declaring the following data members

numberOfBeetsSold - an integer variable which stores the number of beets sold

costPricePerBeet - an integer variable which stores the cost price of a beet

sellingPricePerBeet - an integer variable which stores the selling price of a beet


Create the constructor for Solution class that

Accepts three integer arguments x, y, & z

Initializes the class data members with the arguments as

numberOfBeetsSold: x

costPricePerBeet: y

sellingPricePerBeet: z


Create a member function `Profit()`
Returns the profit/loss using:

profit = (sellingPricePerBeet - costPricePerBeet) x numberOfBeetsSold


Sample Input 1

> 2,3,4

Sample Output 1

2

Explanation 1
Number of beets sold = 2, Cost price per beet = 3 and Selling price per beet = 4. Profit is (4-3)x2 = 2, which is the total profit.
*/