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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        List<List<Integer>>list=new ArrayList<>();
        Queue<TreeNode>q= new LinkedList<>();

        return solve(root,q ,list);
    }

     List<List<Integer>> solve(TreeNode root,Queue<TreeNode> q, List<List<Integer>>list){
        if(root==null) return list;

        boolean lefttoright=true;

        q.add(root);
        while(!q.isEmpty()){
            int n=q.size();
            int first=0;
            int last=n-1;
            // int[] arr = new int[n];
            ArrayList<Integer> arr = new ArrayList<>(Collections.nCopies(n, 0));

            while(n>0){
                n--;
                TreeNode t=q.poll();

if (lefttoright) {
    arr.set(first++, t.val);
} else {
    arr.set(last--, t.val);
}

                if(t.left!=null) q.add(t.left);
                if(t.right!=null) q.add(t.right);
            }
            list.add(arr);
           lefttoright = !lefttoright;
           
        }
        return list;

     }
}