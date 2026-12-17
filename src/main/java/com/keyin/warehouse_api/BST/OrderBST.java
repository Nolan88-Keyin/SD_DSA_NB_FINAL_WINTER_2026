package com.keyin.warehouse_api.BST;

import com.keyin.warehouse_api.BST.OrderNode;
import com.keyin.warehouse_api.model.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderBST {
    OrderNode root;

    // COMPLETE: Fix insertion logic
    public void insert(Order order) {
        root = insertRecursive(root, order);
    }

    private OrderNode insertRecursive(OrderNode current, Order order) {
        if (current == null) {
            return new OrderNode(order);
        }

        // COMPLETE: Fix the comparisons and handle duplicate priority levels.
        // Note: priorityLevel values can repeat across orders.
        // Decide where duplicates should go and be ready to explain your choice.

        if (order.getPriorityLevel() < current.data.getPriorityLevel()) {
            current.left = insertRecursive(current.left, order);
        } else if (order.getPriorityLevel() > current.data.getPriorityLevel()) {
            current.right = insertRecursive(current.right, order);
        } else {
            // COMPLETE: handle duplicate priority levels
            // Duplicates placed in the right subtree.
            current.right = insertRecursive(current.right, order);
        }
        return current;
    }

    // COMPLETE: Implement inorder traversal
    public List<Integer> inorder() {
        List<Integer> priorities = new ArrayList<>();
        inorderRecursive(root, priorities);
        return priorities;
    }

    private void inorderRecursive(OrderNode node, List<Integer> priorities) {
        if (node == null) return;

        inorderRecursive(node.left, priorities);
        priorities.add(node.data.getPriorityLevel());
        inorderRecursive(node.right, priorities);
    }

    // COMPLETE: Fix highest priority logic
    public Order findHighest() {
        if (root == null) {
            return null;
        }

        OrderNode current = root;

        while (current.right != null) {
            current = current.right;
        }

        return current.data;
    }

    public Order findLowest() {
        if (root == null) {
            return null;
        }

        OrderNode current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.data;
    }

}
