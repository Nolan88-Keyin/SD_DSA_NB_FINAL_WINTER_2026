# Application Theory Questions

Answer all questions clearly. Focus on understanding, not length.

## Binary Search Tree

### Why does an inorder traversal of a BST return sorted results? Explain in your own words.

In my BST, values smaller than a node are stored in its left subtree, and larger values are stored in its right subtree. An inorder traversal visits the left subtree, then the node, then the right subtree.

### What happens to the tree if you insert values in order (1,2,3,4,5)? How does this affect performance?

Inserting 1, 2, 3, 4, 5 into my BST will place each value in the right subtree because each number is higher than the previous one. Performance-wise, operations may have to check every node because all comparisons point to the right child.

### What is the difference between average and worst-case time complexity for a BST?

On average, searching and inserting take \(O(\log n)\) time when the tree is reasonably balanced. In the worst case, when the tree becomes unbalanced, these operations can take \(O(n)\) time because they may have to visit every node.

### Where would you place duplicate priority values in your tree? Explain your choice.

My implementation places duplicates in the right subtree. This gives duplicates a consistent location while allowing multiple orders to have the same priority. They still appear next to each other in an inorder traversal. I could also have accomplished this by incrementing a count on any found duplicate.

## Sorting Algorithm

### Explain how your sorting algorithm works step-by-step using a small example.

My project uses insertion sort for product price and stock. It builds a sorted portion of the list one item at a time.

For example, [5, 2, 4]

1. Starting at 5, compare 2 to determine whether it is higher or lower than 5.
2. Since 2 is smaller, it goes to the left of 5: [2, 5].
3. Now compare 4 with 5. 5 is greater so it shifts right again. Then compare 4 with 2. Since 4 is larger, it is inserted after 2.

### What is the time complexity of your algorithm?

Insertion sort has an average and worst-case time complexity of O(n²), and a best-case time complexity of O(n).

### When would your sorting algorithm perform well?

Insertion sorting is best for small data sets or larger sets that are already sorted and require few insertions.

### Why is your sorting algorithm ideal or not ideal for very large datasets?

No. Its average and worst-case O(n²) time means the work can grow quickly as the number of products increases.

## System Design

### Why might you choose to sort data in your application instead of the database?

You might choose to sort data in the application if you require custom sorting logic that isn't supported by standard database operations.

### What is one advantage of using a BST in this system?

Using a BST allows orders to be organized by priority as they are inserted. It also provides efficient retrieval of the highest and lowest priority orders (assuming the tree is balanced) and allows all priorities to be retrieved in sorted order through inorder traversal.

### What is one limitation of your current design?

One limitation of my current design is that the BST can become unbalanced if orders are inserted in a sorted manner, leading to degraded performance. This reduces the efficiency of operations from an average of \(O(\log n)\) to a worst case of \(O(n)\).
