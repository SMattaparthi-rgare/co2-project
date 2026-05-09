package btree;

import java.util.LinkedList;
import java.util.Queue;

/**
 * BTreePrinter.java
 * 
 * Utility class for printing B-Tree structures.
 * Supports:
 * - Level order printing
 * - Detailed node printing
 * - Pretty formatted tree display
 * - Tree summary
 * 
 * Author: Suresh
 */

public class BTreePrinter {

    /**
     * Print complete B-Tree
     * 
     * @param tree BTree object
     */
    public static void printTree(BTree tree) {

        System.out.println("\n======================================");
        System.out.println("           B-TREE VISUALIZER");
        System.out.println("======================================");

        if (tree == null || tree.getRoot() == null) {

            System.out.println("B-Tree is empty.");
            System.out.println("======================================");

            return;
        }

        printLevelOrder(tree.getRoot());

        System.out.println("======================================");
    }

    /**
     * Print tree level by level
     * 
     * @param root Root node
     */
    private static void printLevelOrder(BTreeNode root) {

        Queue<BTreeNode> queue = new LinkedList<>();

        queue.add(root);

        int level = 0;

        while (!queue.isEmpty()) {

            int levelSize = queue.size();

            System.out.println("\nLevel " + level + ":");

            for (int i = 0; i < levelSize; i++) {

                BTreeNode current = queue.poll();

                printNode(current);

                // Add children to queue
                if (!current.isLeaf) {

                    for (int j = 0; j <= current.numberOfKeys; j++) {

                        if (current.children[j] != null) {

                            queue.add(current.children[j]);
                        }
                    }
                }
            }

            level++;
        }
    }

    /**
     * Print a single node
     * 
     * @param node BTreeNode
     */
    public static void printNode(BTreeNode node) {

        System.out.print("[ ");

        for (int i = 0; i < node.numberOfKeys; i++) {

            System.out.print(node.keys[i]);

            if (i != node.numberOfKeys - 1) {
                System.out.print(" | ");
            }
        }

        System.out.print(" ]   ");
    }

    /**
     * Print detailed node information
     * 
     * @param node BTreeNode
     */
    public static void printDetailedNode(BTreeNode node) {

        if (node == null) {

            System.out.println("Node is null.");
            return;
        }

        System.out.println("\n========== NODE DETAILS ==========");

        System.out.println("Leaf Node          : " + node.isLeaf);

        System.out.println("Number of Keys     : " 
                + node.numberOfKeys);

        System.out.print("Keys               : ");

        for (int i = 0; i < node.numberOfKeys; i++) {

            System.out.print(node.keys[i] + " ");
        }

        System.out.println();

        System.out.print("Children Present   : ");

        for (int i = 0; i <= node.numberOfKeys; i++) {

            if (node.children[i] != null) {

                System.out.print("Yes ");

            } else {

                System.out.print("No ");
            }
        }

        System.out.println();

        System.out.println("==================================");
    }

    /**
     * Print inorder traversal
     * 
     * @param tree BTree
     */
    public static void printTraversal(BTree tree) {

        System.out.println("\n========== INORDER TRAVERSAL ==========");

        if (tree == null || tree.getRoot() == null) {

            System.out.println("Tree is empty.");

        } else {

            tree.traverse();
        }

        System.out.println("\n=======================================");
    }

    /**
     * Print tree statistics
     * 
     * @param tree BTree
     */
    public static void printStatistics(BTree tree) {

        System.out.println("\n========== B-TREE STATISTICS ==========");

        if (tree == null) {

            System.out.println("Tree object is null.");
            return;
        }

        System.out.println("Minimum Degree     : " 
                + tree.getMinimumDegree());

        System.out.println("Total Nodes        : " 
                + tree.countNodes());

        System.out.println("Total Keys         : " 
                + tree.countKeys());

        System.out.println("Tree Empty         : " 
                + tree.isEmpty());

        System.out.println("=======================================");
    }

    /**
     * Print tree in hierarchical format
     * 
     * @param tree BTree
     */
    public static void printHierarchicalTree(BTree tree) {

        System.out.println("\n========== HIERARCHICAL B-TREE ==========");

        if (tree == null || tree.getRoot() == null) {

            System.out.println("Tree is empty.");
            return;
        }

        printHierarchy(tree.getRoot(), "", true);

        System.out.println("=========================================");
    }

    /**
     * Recursive hierarchy printer
     * 
     * @param node Current node
     * @param indent Indentation
     * @param last Whether node is last child
     */
    private static void printHierarchy(
            BTreeNode node,
            String indent,
            boolean last) {

        if (node == null) {
            return;
        }

        System.out.print(indent);

        if (last) {

            System.out.print("└── ");

            indent += "    ";

        } else {

            System.out.print("├── ");

            indent += "│   ";
        }

        // Print keys
        System.out.print("[ ");

        for (int i = 0; i < node.numberOfKeys; i++) {

            System.out.print(node.keys[i]);

            if (i != node.numberOfKeys - 1) {
                System.out.print(" | ");
            }
        }

        System.out.println(" ]");

        // Print children recursively
        if (!node.isLeaf) {

            for (int i = 0; i <= node.numberOfKeys; i++) {

                if (node.children[i] != null) {

                    boolean isLastChild = (i == node.numberOfKeys);

                    printHierarchy(
                            node.children[i],
                            indent,
                            isLastChild
                    );
                }
            }
        }
    }

    /**
     * Demo method for printer testing
     * 
     * @param tree BTree
     */
    public static void runPrinterDemo(BTree tree) {

        printTree(tree);

        printTraversal(tree);

        printStatistics(tree);

        printHierarchicalTree(tree);
    }
}