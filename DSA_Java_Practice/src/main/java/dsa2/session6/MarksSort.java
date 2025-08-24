package dsa2.session6;

import java.util.*;


class MarksSort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Student arr[] = new Student[n];

        for (int i = 0; i < n; i++) {

            int id = sc.nextInt();
            String name = sc.next();
            int marks[] = new int[5];

            for (int j = 0; j < 5; j++)
                marks[j] = sc.nextInt();
            arr[i] = new Student(id, name, marks);
        }

        int res[] = marksSort(n, arr);

        for (int j : res) {
            System.out.print(j + " ");
        }
    }

    static int[] marksSort(int n, Student arr[]) {
         // Create a list of students with additional information about total marks
        List<Student> studentList = Arrays.asList(arr);

        // Sort using custom comparator
        studentList.sort((a, b) -> {
            // Compute total marks for both students
            int totalMarksA = Arrays.stream(a.marks).sum();
            int totalMarksB = Arrays.stream(b.marks).sum();

            // Compare by total marks (descending order)
            if (totalMarksB != totalMarksA) {
                return Integer.compare(totalMarksB, totalMarksA);
            }

            // Compare by name (ascending order)
            int nameComparison = a.name.compareTo(b.name);
            if (nameComparison != 0) {
                return nameComparison;
            }

            // Compare by ID (ascending order)
            return Integer.compare(a.id, b.id);
        });

        // Extract sorted IDs
        int[] sortedIds = new int[n];
        for (int i = 0; i < n; i++) {
            sortedIds[i] = studentList.get(i).id;
        }

        return sortedIds;
    }
}

/*
 * Problem Description You are given a list of marks over 5 subjects scored by n
 * students. You need to sort the student by following rules.
 * 
 * The student whose sum of marks will be highest must come at the top of the
 * leaderboard.
 * 
 * Students whose total sum of marks are the same will be sorted alphabetically
 * ascending by name.
 * 
 * In all other cases, student with lesser id will come before in the
 * leaderboard
 * 
 * Input format First line will contain a single integer n number of students.
 * 
 * Next n lines will contain space separated unique integer Id, string S name of
 * the student followed by 5 integers marks scored out of 100.
 * 
 * Output format Print space separated list of sorted ids of the student in a
 * single line
 * 
 * Sample Input 1 3
 * 
 * 1 Alan 45 56 21 32 74
 * 
 * 2 Fabien 95 94 93 92 91
 * 
 * 3 Gamora 85 65 54 65 76
 * 
 * Sample Output 1 2 3 1
 * 
 * Explanation 1 Fabien has the most marks obtained and then Gamora and followed
 * by Alan
 * 
 * Constraints 1<=n<=50000
 * 
 * 1<=|S|<=10
 * 
 * Name of the Student will be in alphabetically lowercase characters.
 * 
 * 1<=Marks[i]<=100
 * 
 * 1<=Student id<=10^7
 * 
 * Student id will be unique for each student
 */
