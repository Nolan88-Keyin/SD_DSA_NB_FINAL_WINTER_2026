package com.keyin.warehouse_api.bst;

import com.keyin.warehouse_api.model.Order;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class OrderBSTTest {
    @Test
    void inorderReturnsSortedPrioritiesIncludingDuplicates() {
        OrderBST tree = new OrderBST();
        for (int priority : List.of(5, 2, 8, 5, 1, 10)) {
            tree.insert(order(priority));
        }

        assertEquals(List.of(1, 2, 5, 5, 8, 10), tree.inorder());
    }

    @Test
    void findsHighestAndLowestOrders() {
        OrderBST tree = new OrderBST();
        Order lowest = order(1);
        Order highest = order(10);
        tree.insert(order(5));
        tree.insert(highest);
        tree.insert(lowest);

        assertSame(highest, tree.findHighest());
        assertSame(lowest, tree.findLowest());
    }

    @Test
    void emptyTreeHasNoPrioritiesOrExtremes() {
        OrderBST tree = new OrderBST();

        assertEquals(List.of(), tree.inorder());
        assertNull(tree.findHighest());
        assertNull(tree.findLowest());
    }

    private static Order order(int priority) {
        Order order = new Order();
        order.setPriorityLevel(priority);
        return order;
    }
}
