package com.example;

public class Solution450 {
    public static void main(String[] args) {
        Solution450 solution = new Solution450();
        TreeNode root = new TreeNode(5);
        root.left = new TreeNode(3);
        root.right = new TreeNode(6);
        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(7);
        solution.deleteNode(root, 3);
        System.out.println(root);
    }

    public TreeNode deleteNode(TreeNode root, int key) {
        TreeNode[] targets = findItselfAndParent(root, key);
        TreeNode parent = targets[0];
        TreeNode itself = targets[1];

        if (null == itself) {
            return root;
        }

        if (null == parent) {
            if (null == itself.left && null == itself.right) {
                return null;
            }
            if (null == itself.left) {
                return itself.right;
            }
            if (null == itself.right) {
                return itself.left;
            }
            TreeNode pos = findRight(itself.left);
            pos.right = itself.right;
            return itself.left;
        }

        if (null == itself.left && null == itself.right) {
            if (parent.left != null && parent.left.val == key) {
                parent.left = null;
                return root;
            }

            if (parent.right != null && parent.right.val == key) {
                parent.right = null;
                return root;
            }
        }

        if (null == itself.left) {

            if (parent.left != null && parent.left.val == key) {
                parent.left = itself.right;
                return root;
            }

            if (parent.right != null && parent.right.val == key) {
                parent.right = itself.right;
                return root;
            }

        }
        if (null == itself.right) {
            if (parent.left != null && parent.left.val == key) {
                parent.left = itself.left;
                return root;
            }

            if (parent.right != null && parent.right.val == key) {
                parent.right = itself.left;
                return root;
            }
        }

        TreeNode pos = findRight(itself.left);
        pos.right = itself.right;
        if (parent.left != null && parent.left.val == key) {
            parent.left = itself.left;
            return root;
        }
        parent.right = itself.left;
        return root;
    }

    TreeNode findRight(TreeNode treeNode) {
        while (treeNode != null && treeNode.right != null) {
            treeNode = treeNode.right;
        }
        return treeNode;
    }

    // parent self
    public TreeNode[] findItselfAndParent(TreeNode root, int key) {

        if (null == root) {
            TreeNode[] ans = new TreeNode[2];
            ans[0] = null;
            ans[1] = null;
            return ans;
        }

        if (root.val == key) {
            TreeNode[] ans = new TreeNode[2];
            ans[0] = null;
            ans[1] = root;
            return ans;
        }

        if (root.left != null && root.left.val == key) {
            TreeNode[] ans = new TreeNode[2];
            ans[0] = root;
            ans[1] = root.left;
            return ans;
        }

        if (root.right != null && root.right.val == key) {
            TreeNode[] ans = new TreeNode[2];
            ans[0] = root;
            ans[1] = root.right;
            return ans;
        }


        if (root.val > key) {
            return findItselfAndParent(root.left, key);
        }

        return findItselfAndParent(root.right, key);

    }


}

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}
