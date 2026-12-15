package com.keyin.warehouse_api.BST;

import com.keyin.warehouse_api.model.Order;

public class OrderBST {
    TreeNode root;

    // TODO: Fix insertion logic
    public void insert(Order order) {
        root = insertRecursive(root, order);
    }

    private TreeNode insertRecursive(TreeNode current, Order order) {
        if (current == null) {
            return new TreeNode(order);
        }

        // TODO: Fix the comparisons and handle duplicate priority levels.
        if (order.getPriorityLevel() < current.data.getPriorityLevel()) {
            current.right = insertRecursive(current.right, order);
        } else if (order.getPriorityLevel() > current.data.getPriorityLevel()) {
            current.left = insertRecursive(current.left, order);
        } else {
            // TODO: handle duplicate priority levels
        }

        return current;
    }

    // TODO: Implement inorder traversal
    public void inorder(TreeNode node) {
        if (node == null) return;

        System.out.println(node.data.getPriorityLevel());
    }

    // TODO: Fix highest priority logic
    public Order findHighest() {
        TreeNode current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.data;
    }
}
