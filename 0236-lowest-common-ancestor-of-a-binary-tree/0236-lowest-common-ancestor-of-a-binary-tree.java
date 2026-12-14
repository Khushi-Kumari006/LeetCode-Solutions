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
    TreeNode res = null;
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        int s = LCA(root,p,q);
        return res;
    }
    int LCA(TreeNode root,TreeNode p,TreeNode q){
        if(root==null) return 0;
        int left = LCA(root.left,p,q);
        int right = LCA(root.right,p,q);
        int self = (root==p || root==q)?1:0;
        int sum=left+right+self;
        if(sum==2){
            res=root;
            return 1;
        }
        return sum;
    }
}