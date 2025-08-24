package dsa1.session7;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BinaryTreeLevelOrderTraversal {

	public List<List<Integer>> binaryTreeLevelOrderTraversal(TreeNode root) {
        List<List<Integer>> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList();

        if(root == null)
            return result;

        queue.add(root);

        while(!queue.isEmpty()){
            int size = queue.size();

            List<Integer> level = new ArrayList<>();

            for (int i= 0; i < size ; i++) {
                TreeNode curr = queue.remove();

                level.add((int) curr.val);

                if (curr.left != null)
                    queue.add(curr.left);

                if (curr.right != null)
                    queue.add(curr.right);
            }
            result.add(level);
        }
        return result;
    }
}

/*
 * Problem Description Given a binary tree, return the level order traversal of
 * its nodes' values.(ie, from left to right, level by level).
 * 
 * 
 * Note that input and output are being handled by a main() method behind the
 * scenes, so you do NOT have to implement the main() method or any I/O here.
 * The inputs are sent as arguments to the function you have to implement.
 * 
 * 
 * You’d have to implement the function defined in the stub, use the arguments,
 * and return the answer based on the return type of the function.
 * 
 * 
 * The structure of the tree is given as a reference for you while writing the
 * code. Do not make any modifications to it, or any of the rest of the stub, or
 * the tests would fail
 * 
 * Input Format First line contains one integer N denoting the number of
 * elements in the array
 * 
 * Next line contains N words denoting the elements of Binary Tree where null
 * means no element.
 * 
 * Constraints 1<=N<=10^5
 * 
 * 1<=Ai<=10^9
 * 
 * Output Format Print elements of each level in a separate line.
 * 
 * Sample Input 1 4
 * 
 * 4 3 2 1
 * 
 * 1 2 3
 * 
 * 2 4 -1
 * 
 * 3 -1 -1
 * 
 * 4 -1 -1
 * 
 * Treeview:
 * 
 * image
 * 
 * Sample Output 1 4
 * 
 * 3 2
 * 
 * 1
 * 
 * Sample Input 2 5
 * 
 * 5 5 2 4 5
 * 
 * 1 2 3
 * 
 * 2 -1 4
 * 
 * 3 -1 5
 * 
 * 4 -1 -1
 * 
 * 5 -1 -1
 * 
 * Treeview:
 * 
 * image
 * 
 * Sample Output 2 5
 * 
 * 5 2
 * 
 * 4 5
 */
