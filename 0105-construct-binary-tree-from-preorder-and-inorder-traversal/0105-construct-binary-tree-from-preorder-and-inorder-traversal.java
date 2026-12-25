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
    int idx=0;
    public TreeNode helper(int [] preorder , int low , int high , HashMap<Integer,Integer> map){
        if(low>high) return null;

        TreeNode temp = new TreeNode(preorder[idx]);
        int divIdx = map.get(preorder[idx]);
        idx++;

        temp.left = helper(preorder,low,divIdx-1,map);
        temp.right = helper(preorder,divIdx+1,high,map);

        return temp;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return helper(preorder,0,preorder.length-1,map);
    }
}