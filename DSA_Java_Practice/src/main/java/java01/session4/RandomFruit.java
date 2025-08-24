package java01.session4;

import java.util.Random;

public class RandomFruit {

	String Fruit = "";

	public RandomFruit(){
        String[] fa = new String[]{"apple", "banana", "orange"};   
        Random r = new Random();
        int index = r.nextInt(fa.length);
        Fruit = fa[index];
    }

	public String GetFruit() {
		return Fruit;
	}

	public static void main(String args[]) {
		RandomFruit obj1 = new RandomFruit();
		System.out.println(obj1.GetFruit());
		RandomFruit obj2 = new RandomFruit();
		System.out.println(obj2.GetFruit());
	}
}

/*
Problem Description
In the class Solution,

Add a String data attribute named Fruit.

This attribute, Fruit, should get initialized to a random fruit among ["apple","banana","orange"], in the constructor of this class. Create this constructor.

Implement a member function named GetFruit() which returns the attribute Fruit.


Hint: Initialize a String array (with these fruit names) as an additional class attribute. In the constructor, randomly pick one of these fruit names and assign it to the Fruit attribute.

Hint: Use Random.nextInt() library method to randomly pick an index of an array.

Eg : new Random().nextInt(arr.length) will randomly return an index from 0 to arr.length. Learn to read Java documentation - https://docs.oracle.com/javase/8/docs/api/java/util/Random.html


Sample Outputs
banana

orange

apple

orange

apple

banana

Explanation 1
Each time a new object is created, a fruit is picked randomly from the three options and assigned to the Fruit attribute. The GetFruit() method returns this attribute value which gets printed.
*/