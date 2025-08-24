package java01.session4;

public class TitleOfTournament {

	static String chessGrandmaster(String[] x) {
		int totalWin = 0;
		int totalLoss = 0;

		for (int i = 0; i < x.length; i++) {
			if (x[i].equals("Win")) {
				totalWin++;
			} else {
				totalLoss++;
			}
		}

		if (totalWin >= 5) {
			return "Grand Master";
		} else if (totalWin == 0) {
			return "Master";
		} else {
			return "International Master";
		}
	}

	public static void main(String args[]) {
		assert chessGrandmaster(new String[] { "Loss", "Loss", "Loss" }).equals("Master")
				: "Expect \"Master\" for no wins";
		assert chessGrandmaster(new String[] { "Win", "Win", "Win" }).equals("International Master")
				: "Expect \"International Master\" for 3 wins";
		assert chessGrandmaster(new String[] { "Win", "Win", "Win", "Win", "Win" }).equals("Grand Master")
				: "Expect \"Grand Master\" for 5 wins";
		System.out.println("All test cases in main function passed");

	}
}

/*
Problem Description
The chess title hierarchy is as follows:

Grand Master

International Master

Master


Currently, Arjun Singh holds the title of "International Master" in chess. His ambition is to achieve the rank of “Grand Master”. He has recently completed his last chess tournament for the year.


To attain the "Grand Master" title, Arjun must secure at least 5 victories.

However, if he fails to win any games, he gets demoted to Master.


Implement the function chessGrandmaster() that:

Accepts an array of strings x as argument that

has values either"Win” or "Loss” that indicates the results each game of Arjun at the tournament
Returns a string that is the title Arjun will be holding after the tournament.


Hints
Understand the logic clearly and implement them using conditionals.

Not winning a single game demotes him to Master. Winning at least 5 games makes him GrandMaster. Else, he stays an International Master.


Sample Input 1

> {"Loss", "Loss", "Win", "Loss", “Loss”}

Sample Output 1

International Master

Explanation 1
Arjun neither won 5 games nor lost all games. so he retains the International Master title.
*/