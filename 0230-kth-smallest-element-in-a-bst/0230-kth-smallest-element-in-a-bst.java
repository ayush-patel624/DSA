/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    void helper(TreeNode root , int k , PriorityQueue<Integer> pq ){
        if(root==null) return ;

        helper(root.left,k,pq);
        if(pq.size()<k){
            pq.add(root.val);
        }else{
            if(root.val < pq.peek()){
                pq.remove();
                pq.add(root.val);
            }
        }
        helper(root.right,k,pq);
    }
    public int kthSmallest(TreeNode root, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>(Collections.reverseOrder());
        helper(root,k,pq);
        return pq.remove();
    }
}