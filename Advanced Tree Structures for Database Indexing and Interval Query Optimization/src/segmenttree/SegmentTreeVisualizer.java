package segmenttree;

/**
 * SegmentTreeVisualizer.java
 *
 * Visualizes Segment Tree structure
 * in hierarchical and array formats.
 *
 * Features:
 * - Tree visualization
 * - Level-wise display
 * - Recursive tree structure
 * - Query visualization
 * - Update visualization
 *
 * Author: Suresh
 */

public class SegmentTreeVisualizer {

    // SegmentTree object
    private SegmentTree segmentTree;

    /**
     * Constructor
     *
     * @param segmentTree SegmentTree object
     */
    public SegmentTreeVisualizer(
            SegmentTree segmentTree) {

        this.segmentTree = segmentTree;
    }

    /**
     * Display complete visualization
     */
    public void visualizeTree() {

        System.out.println(
                "\n======================================"
        );

        System.out.println(
                "        SEGMENT TREE VISUALIZER"
        );

        System.out.println(
                "======================================"
        );

        displayInputArray();

        displayTreeArray();

        displayHierarchicalTree();

        System.out.println(
                "======================================"
        );
    }

    /**
     * Display original input array
     */
    public void displayInputArray() {

        int[] input =
                segmentTree.getInputArray();

        System.out.println(
                "\n======= ORIGINAL INPUT ARRAY ======="
        );

        for (int i = 0; i < input.length; i++) {

            System.out.println(
                    "Index "
                            + i
                            + " -> "
                            + input[i]
            );
        }

        System.out.println(
                "===================================="
        );
    }

    /**
     * Display segment tree array
     */
    public void displayTreeArray() {

        int[] tree =
                segmentTree.getSegmentTree();

        System.out.println(
                "\n======= SEGMENT TREE ARRAY ======="
        );

        for (int i = 0; i < tree.length; i++) {

            System.out.println(
                    "Tree[" + i + "] = "
                            + tree[i]
            );
        }

        System.out.println(
                "=================================="
        );
    }

    /**
     * Display hierarchical tree structure
     */
    public void displayHierarchicalTree() {

        System.out.println(
                "\n======= HIERARCHICAL TREE ======="
        );

        int[] tree =
                segmentTree.getSegmentTree();

        int size =
                segmentTree.getSize();

        displayRecursive(
                tree,
                0,
                0,
                size - 1,
                "",
                true
        );

        System.out.println(
                "================================="
        );
    }

    /**
     * Recursive visualization helper
     *
     * @param tree Segment tree array
     * @param treeIndex Current tree index
     * @param start Range start
     * @param end Range end
     * @param indent Indentation
     * @param isLast Is last child
     */
    private void displayRecursive(
            int[] tree,
            int treeIndex,
            int start,
            int end,
            String indent,
            boolean isLast) {

        if (treeIndex >= tree.length) {
            return;
        }

        // Print indentation
        System.out.print(indent);

        if (isLast) {

            System.out.print("└── ");

            indent += "    ";

        } else {

            System.out.print("├── ");

            indent += "│   ";
        }

        // Print node details
        System.out.println(
                "["
                        + start
                        + " - "
                        + end
                        + "]"
                        + " => "
                        + tree[treeIndex]
        );

        // Leaf node stop
        if (start == end) {
            return;
        }

        int mid =
                start + (end - start) / 2;

        // Left child
        displayRecursive(
                tree,
                2 * treeIndex + 1,
                start,
                mid,
                indent,
                false
        );

        // Right child
        displayRecursive(
                tree,
                2 * treeIndex + 2,
                mid + 1,
                end,
                indent,
                true
        );
    }

    /**
     * Visualize range sum query
     *
     * @param start Start index
     * @param end End index
     */
    public void visualizeRangeSumQuery(
            int start,
            int end) {

        System.out.println(
                "\n======= RANGE SUM VISUALIZATION ======="
        );

        int result =
                segmentTree.rangeSumQuery(
                        start,
                        end
                );

        System.out.println(
                "Query Range : ["
                        + start
                        + ", "
                        + end
                        + "]"
        );

        System.out.println(
                "Computed Sum: "
                        + result
        );

        System.out.println(
                "======================================="
        );
    }

    /**
     * Visualize minimum query
     *
     * @param start Start index
     * @param end End index
     */
    public void visualizeMinimumQuery(
            int start,
            int end) {

        System.out.println(
                "\n==== RANGE MINIMUM VISUALIZATION ===="
        );

        int result =
                segmentTree.rangeMinimumQuery(
                        start,
                        end
                );

        System.out.println(
                "Query Range  : ["
                        + start
                        + ", "
                        + end
                        + "]"
        );

        System.out.println(
                "Minimum Value: "
                        + result
        );

        System.out.println(
                "====================================="
        );
    }

    /**
     * Visualize update operation
     *
     * @param index Update index
     * @param newValue New value
     */
    public void visualizeUpdate(
            int index,
            int newValue) {

        System.out.println(
                "\n======= UPDATE VISUALIZATION ======="
        );

        System.out.println(
                "Updating Index : "
                        + index
        );

        System.out.println(
                "New Value      : "
                        + newValue
        );

        segmentTree.update(
                index,
                newValue
        );

        System.out.println(
                "Tree Updated Successfully."
        );

        displayHierarchicalTree();

        System.out.println(
                "===================================="
        );
    }

    /**
     * Display complexity analysis
     */
    public void displayComplexityAnalysis() {

        System.out.println(
                "\n======= COMPLEXITY ANALYSIS ======="
        );

        System.out.println(
                "Build Tree        : O(n)"
        );

        System.out.println(
                "Range Sum Query   : O(log n)"
        );

        System.out.println(
                "Range Min Query   : O(log n)"
        );

        System.out.println(
                "Point Update      : O(log n)"
        );

        System.out.println(
                "Space Complexity  : O(4n)"
        );

        System.out.println(
                "==================================="
        );
    }

    /**
     * Run full visualization demo
     */
    public void runVisualizationDemo() {

        System.out.println(
                "\n========================================="
        );

        System.out.println(
                "      SEGMENT TREE VISUALIZATION DEMO"
        );

        System.out.println(
                "========================================="
        );

        visualizeTree();

        visualizeRangeSumQuery(1, 4);

        visualizeMinimumQuery(2, 5);

        visualizeUpdate(3, 99);

        displayComplexityAnalysis();

        System.out.println(
                "========================================="
        );
    }

    /**
     * Get SegmentTree object
     *
     * @return SegmentTree
     */
    public SegmentTree getSegmentTree() {

        return segmentTree;
    }
}