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
    List<Integer> res = new ArrayList<>();
    void helper(TreeNode root){
        if(root==null) return;

        helper(root.left);
        res.add(root.val);
        helper(root.right);
    }
    public boolean isValidBST(TreeNode root) {
        helper(root);

        for(int i=0;i<res.size();i++){
            if(i!=0 && res.get(i)<=res.get(i-1)) return false;
        }
        return true;
    }
}