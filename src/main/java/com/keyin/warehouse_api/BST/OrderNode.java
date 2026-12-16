package com.keyin.warehouse_api.BST;

import com.keyin.warehouse_api.model.Order;

class OrderNode {
    Order data;
    OrderNode left;
    OrderNode right;

    public OrderNode(Order data) {
        this.data = data;
    }
}
