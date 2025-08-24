package dsa2.session8;

import java.util.*;

class KthSmallestElementInMatrix{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        List<ArrayList<Integer>>Matrix = new ArrayList<ArrayList<Integer>>();
        for (int i = 0; i < n; i++) {
            ArrayList<Integer>row = new ArrayList<>();
            for (int j = 0; j < n; j++) {
                row.add(sc.nextInt());
            }
            Matrix.add(row);
        }
        int ans = kthSmallestElementInMatrix(Matrix,k);
        System.out.print(ans);
    }

    static int kthSmallestElementInMatrix(List<ArrayList<Integer>>Matrix, int k){
        // Min-heap to store elements along with their positions (row, column)
        PriorityQueue<Element> minHeap = new PriorityQueue<>(new Comparator<Element>() {
            public int compare(Element e1, Element e2) {
                return Integer.compare(e1.value, e2.value);
            }
        });
        
        // Initialize the heap with the first element of each row
        for (int i = 0; i < Matrix.size(); i++) {
            minHeap.offer(new Element(Matrix.get(i).get(0), i, 0));
        }

        // Extract the smallest element k times
        Element current = null;
        for (int i = 0; i < k; i++) {
            current = minHeap.poll();
            int row = current.row;
            int col = current.col;
            
            // If there is a next element in the same row, push it to the heap
            if (col + 1 < Matrix.get(row).size()) {
                minHeap.offer(new Element(Matrix.get(row).get(col + 1), row, col + 1));
            }
        }
        
        // The Kth smallest element is stored in current
        return current.value;
    }
    
    // Helper class to store element along with its row and column position
    static class Element {
        int value;
        int row;
        int col;

        Element(int value, int row, int col) {
            this.value = value;
            this.row = row;
            this.col = col;
        }
    }
}

/*
 * Problem Description
Given nxn matrix where each of the rows and columns are sorted in ascending order, find the kth smallest element in the matrix.

Note that it is the kth smallest element in the sorted order, not the kth distinct element.

Input format
First line contains two integers. N, denoting the size of the square matrix and K where we have to find the Kth Smallest element.

Next N lines contain N integers each denoting the elements of the matrix.

Output format
Single containing one integer denoting the Kth smallest element.

Sample Input 1
3 8

1 5 9

10 11 13

12 13 15

Sample Output 1
13

Explanation 1
If written in non-decreasing order, elements are,

1 5 9 10 11 12 13 13 15

Hence, 8th smallest element is 13.

Constraints
1<=N<=1000

0<=Ai<=10^9

1<=K<=N^2
 */
