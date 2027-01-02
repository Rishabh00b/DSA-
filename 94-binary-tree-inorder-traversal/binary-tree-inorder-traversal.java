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
    public List<Integer> inorderTraversal(TreeNode root) {
        ArrayList<Integer> list=new ArrayList<>();
        return fun(root,list);
    }
    List<Integer> fun(TreeNode root, ArrayList<Integer> list){
        if(root==null) return list;
        fun(root.left,list);
        list.add(root.val);
        fun(root.right,list);
        return list;
    }

}