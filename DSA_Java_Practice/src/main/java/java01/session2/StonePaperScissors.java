package java01.session2;

public class StonePaperScissors {
	
	static String stonePaperScissor(String s1, String s2) {

        if (s1.equals(s2)){
          return "Share it!";
        } if (s1.equals("Stone") && s2.equals("Scissor")){
          return "Tom";
        } else if (s1.equals("Scissor") && s2.equals("Paper")){
          return "Tom";
        } else if (s1.equals("Paper") && s2.equals("Stone")){
          return "Tom";
        } else {
          return "Jerry";
        }
    }

    public static void main(String args[]) {
        assert (stonePaperScissor("Stone", "Paper").equals("Jerry")) : "Expect \"Jerry\" for input = \" Stone\", \" Paper\" ";
        assert (stonePaperScissor("Stone", "Stone").equals("Share it!")) : "Expect \"Share it!\" for input = \" Stone\", \" Stone\" ";
      System.out.println("All test cases in main function passed");
    }
  
}

/*
Problem Description
Tom and Jerry have decided to play the classic Stone-Paper-Scissor game to decide who gets to have the cake kept in the fridge. You are given their choices as input. In case the first player wins, return "Tom", else if the second player wins, return "Jerry", else return "Share it!".


At each turn, either player chooses Stone, Paper or Scissor.

Based on the rules given below in the format of A beats B, the person who choses A wins the game. If both choose the same option then the result is "Share it!".

Stone beats Scissor

Scissor beats Paper

Paper beats Stone


Sample Input 1
"Stone" "Paper"

Sample Output 1
Jerry

Explanation 1
As Paper beats Stone, Jerry wins.
*/