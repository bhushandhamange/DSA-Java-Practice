package java01.session3;

public class FindSeatNumber {
	public static int findFriendSeatNo(String[] arr1, String[] arr2) {
        String friend = "";
        int i = 0;
        boolean found = false;
        for ( ; i < arr1.length; i++){
            if(arr1[i].equals("Mridula")){
                break;
            }
        }
        friend = arr1[i-1];

        for(; i < arr2.length; i++){
            if(arr2[i].equals(friend)){
                found = true;
                break;
            }
        }
        if(found){
            return i;    
        } else {
            return -1;
        }
    }

    public static void main(String args[]) {

        String arr1[] = {"Raghu", "Goli", "Farhat", "Mridula", "Rahul"};
        String arr2[] = {"Mridula", "Raghu", "Goli", "Farhat"};
        assert findFriendSeatNo(arr1, arr2) == 3 : "Expect 3 for ([\"Raghu\", \"Goli\", \"Farhat\", \"Mridula\", \"Rahul\"],[\"Mridula\", \"Raghu\", \"Goli\", \"Farhat\"])";
        System.out.println("All test cases in main function passed");

    }
}

/*
Problem Description
Two arrays are given.

The first array represents the names of the people who are waiting in a queue to enter the movie theater, in their waiting order.

In the second array, the index denotes the seat number (Seat numbers start from 0) and the value gives the name of the person in that seat.


The person who stands before Mridula (i.e the name that comes before Mridula in the first array) in the queue is her friend.

Find Mridula’s friend’s seat number using the second array and return the seat number.

Return -1 if that friend doesn't have a seat number.


It's guaranteed that there will always be someone before Mridula.


Hint: Iterate over the first array, find and store the friend’s name in a variable.

Hint: Iterate over the second array to find the friend’s name and their corresponding seat number.


Sample Input 1
["Raghu", "Goli", "Farhat", "Mridula", "Rahul"]

["Mridula", "Raghu", "Goli", "Farhat"]

Sample Output 1
3

Explanation 1
From the first array, Farhat is before Mridula in the queue. So he is Mridula’s friend.

The seat number of Farhat is 3, since that’s the index for Farhat in the second array.
*/