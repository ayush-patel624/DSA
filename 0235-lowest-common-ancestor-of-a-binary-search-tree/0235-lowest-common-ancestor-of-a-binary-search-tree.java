/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */

class Solution {
    TreeNode res=null;
    int helper(TreeNode root , TreeNode p , TreeNode q){
        if(root==null) return 0;
        int tot=0;
        if(root==p || root==q)  tot=1 ;
        int left = helper(root.left,p,q);
        int right = helper(root.right,p,q);

        if(tot+left+right >= 2 && res==null) res=root;

        return tot+left+right;
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        helper(root,p,q);
        return res;
    }
}