package java01.session6;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class FixTheBug {
	
	public Set<Integer> setx = new HashSet<>();

    public void AddAll(int[] numbers) {
        for (int number : numbers) {
             setx.add(number);
        }   
    }

    public void removal(int number) {
        setx.remove(number);
    }

    public String showContent() {
        return Arrays.toString(setx.toArray());
    }

    public static void main(String args[]) {
    	FixTheBug obj = new FixTheBug();
        obj.AddAll(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10});
        obj.removal(9);
        assert obj.showContent().equals("[1, 2, 3, 4, 5, 6, 7, 8, 10]") : "Expect [1, 2, 3, 4, 5, 6, 7, 8, 10] when the input is [1, 2, 3, 4, 5, 6, 7, 8, 9, 10] and 9 is removed" ;
        System.out.println("All test cases in main function passed");
    }
}
