package java01.session6;

import java.util.Arrays;
import java.util.List;

public class UpdateMarks {
	
	public static List<Integer> updateMarks(List<Integer> list, int rollNo, int marks) {
        if(rollNo > 0){
            list.set(rollNo -1, marks);  
        }
        return list;
    }

    public static void main(String args[]) {
        List<Integer> list = Arrays.asList(12, 35, 67, 89, 9);
        assert list.equals(updateMarks(list, 4, 98)) : "Expect [12, 35, 67, 89, 98] after updating rollNo = 4";
        System.out.println("All test cases in main function passed");
    }
}

/*
Problem Description
In a school, one of the class teachers was updating the internal marks of all students. She incorrectly entered the marks of a particular student. Given the roll no of the student (which is the same as the index in the list) and the correct marks, update the list and return it.


Hint: Use set() method to replace an element at an index in arraylist.


Sample Input 1
[12, 35, 67, 89, 9]

4

98

Sample Output 1
[12, 35, 67, 89, 98]

Explanation 1
Student marks at index 4 is updated to 98 in the list and the list is returned.
*/