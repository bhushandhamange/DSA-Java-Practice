package java01.session4;

public class WhoWonFight {

	static class Fighter {
		public String name;
		public int health, damagePerAttack;

		public Fighter(String name, int health, int damagePerAttack) {
			this.name = name;
			this.health = health;
			this.damagePerAttack = damagePerAttack;
		}
	}

	public static String fightClub(Fighter fighter1, Fighter fighter2) {
		while (fighter1.health <= 0 || fighter2.health <= 0) {
			fighter2.health = fighter2.health - fighter1.damagePerAttack;
			fighter1.health = fighter1.health - fighter2.damagePerAttack;
		}

		if (fighter1.health > 0) {
			return fighter1.name;
		} else {
			return fighter2.name;
		}
	}

	public static void main(String args[]) {
		assert fightClub(new Fighter("Lew", 10, 2), new Fighter("Harry", 5, 4)).equals("Lew")
				: "Expect \"Lew\" for (Lew,10,2) and (Harry,5,4)";
		System.out.println("All test cases in main function passed");
	}
}

/*
Problem Description
There are two new fighters in the Fight Club tonight. According to the rules "if this is your first night at the Fight Club, you have to fight."

You are given two objects as input, representing Fighter1 and Fighter2. Each fighter has these attributes - "health" and “damage”. “health” value represents their current health and the value of “damage” represents the loss of health caused by them to their opponent per attack. The two fighters attack each other in alternate turns. The Fighter1 strikes first.

With each attack, the fighter’s "health" is reduced by the “damage” caused by their attacker. The fighter whose “health” first reaches less than or equal to zero, loses.


Find out the winner and return that Fighter’s name.
Hint: We can write a loop to do this. Or we can also calculate how many attacks each Fighter needs to bring the opponent's strength to 0. The fighter with fewer attacks needed wins.

Hint: Health (of opponent) divided by damage per attack (of fighter) gives the total number of attacks that the fighter needs. Calculate this for each fighter. Use Math.ceil() to round off the calculated decimal value upward to the nearest integer.


Sample Input 1
Jin 100 9 Lei 100 10

Sample Output 1
Lei

Explanation 1
Jin is Fighter1 and strikes first, Lei’s (Fighter2) strength reduces from 100 to 91 (reduces by 9).

Lei strikes Jin next, Jin’s strength reduces from 100 to 90 (reduces by 10)

Jin strikes next, Lei’s strength reduces from 91 to 82

Lei strikes next, Jin’s strength reduces from 90 to 80

And so on

With this sequence, Jin’s strength goes to zero first. Hence, Lei wins.


Or we can calculate the number of attacks each fighter needs to defeat the other.

Number of attacks that Jin needs = 100/9 = 12 (rounded upwards)

Number of attacks that Lei needs = 100/10 = 10. As Lei needs fewer attacks than Jin, Lei wins.
*/