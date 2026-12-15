package com.keyin.warehouse_api.BST;

import com.keyin.warehouse_api.model.Order;

public class OrderBST {
    OrderNode root;

    // TODO: Fix insertion logic
    public void insert(Order order) {
        root = insertRecursive(root, order);
    }

    private OrderNode insertRecursive(OrderNode current, Order order) {
        if (current == null) {
            return new OrderNode(order);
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
    public void inorder(OrderNode node) {
        if (node == null) return;

        System.out.println(node.data.getPriorityLevel());
    }

    // TODO: Fix highest priority logic
    public Order findHighest() {
        OrderNode current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.data;
    }
}
