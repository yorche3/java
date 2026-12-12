package efficient_sort;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import efficient_sort.EfficientSort.RedBlackNode;
import efficient_sort.EfficientSort.RedBlackTree;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.UnaryOperator;
import org.junit.jupiter.api.Test;

public class EfficientSortTest {

    private record SortCase(String name, int[] standardInput, int[] standardOutput) {
    }

    private static final int[] ABSENT_INPUT = null;

    private static final List<SortCase> CASES = List.of(
            new SortCase("unordered sequence", new int[] {12, 11, 13, 5, 6, 7},
                    new int[] {5, 6, 7, 11, 12, 13}),
            new SortCase("sequence with duplicates", new int[] {4, 10, 3, 5, 1, 4},
                    new int[] {1, 3, 4, 4, 5, 10}),
            new SortCase("all equal", new int[] {5, 5, 5}, new int[] {5, 5, 5}),
            new SortCase("ascending", new int[] {1, 2, 3, 4, 5}, new int[] {1, 2, 3, 4, 5}),
            new SortCase("reverse-ordered sequence", new int[] {9, 8, 7, 6, 5, 4},
                    new int[] {4, 5, 6, 7, 8, 9}),
            new SortCase("odd sized sequence", new int[] {3, 1, 2}, new int[] {1, 2, 3}),
            new SortCase("even sized sequence", new int[] {4, 2, 1, 3}, new int[] {1, 2, 3, 4}),
            new SortCase("sequence with negatives", new int[] {0, -5, 7, -2, 3},
                    new int[] {-5, -2, 0, 3, 7}),
            new SortCase("two elements descending", new int[] {2, 1}, new int[] {1, 2}),
            new SortCase("two elements ascending", new int[] {1, 2}, new int[] {1, 2}),
            new SortCase("two elements equal", new int[] {1, 1}, new int[] {1, 1}),
            new SortCase("repeated negatives", new int[] {-1, 0, -1}, new int[] {-1, -1, 0}),
            new SortCase("single element", new int[] {1}, new int[] {1}),
            new SortCase("empty sequence", new int[] {}, new int[] {}));

    private static final Map<String, UnaryOperator<int[]>> MUTABLE = new LinkedHashMap<>();
    private static final Map<String, UnaryOperator<int[]>> PRESERVING = new LinkedHashMap<>();

    static {
        MUTABLE.put("quickSort", EfficientSort::quickSort);
        MUTABLE.put("heapSort", EfficientSort::heapSort);
        PRESERVING.put("mergeSort", EfficientSort::mergeSort);
        PRESERVING.put("redBlackTreeSort", EfficientSort::redBlackTreeSort);
    }

    private static final int[][] TREE_INPUTS = {
            {1, 2}, {3, 2, 1}, {3, 1, 2}, {1, 2, 3, 4, 5, 6, 7}, {7, 6, 5, 4, 3, 2, 1},
            {2, 2, 1, 3, 2}};

    private static void assertSortCases(String algorithm, UnaryOperator<int[]> sort,
            boolean mutable) {
        for (SortCase c : CASES) {
            String subject = algorithm + " on " + c.name();
            int[] input = c.standardInput().clone();
            int[] original = c.standardInput().clone();
            int[] output = sort.apply(input);
            assertNotNull(output, subject + " should return a present sequence");
            assertArrayEquals(c.standardOutput(), output,
                    subject + " should return the sorted sequence");
            assertEquals(original.length, output.length,
                    subject + " should preserve the length");
            if (mutable) {
                assertSame(input, output, subject + " should keep the input identity");
                assertArrayEquals(c.standardOutput(), input,
                        subject + " should contain the output in the input");
            } else {
                assertNotSame(input, output, subject + " should return another container");
                assertArrayEquals(original, input, subject + " should not alter the input");
            }
        }
    }

    @Test
    public void mutableSortsOrderEveryCase() {
        MUTABLE.forEach((name, sort) -> assertSortCases(name, sort, true));
    }

    @Test
    public void preservingSortsOrderEveryCase() {
        PRESERVING.forEach((name, sort) -> assertSortCases(name, sort, false));
    }

    @Test
    public void absentInputReturnsAbsentDistinctFromPresentSequences() {
        Map<String, UnaryOperator<int[]>> all = new LinkedHashMap<>(MUTABLE);
        all.putAll(PRESERVING);
        all.forEach((name, sort) -> {
            assertNull(sort.apply(ABSENT_INPUT), name + " should return absent for absent input");
            assertNotNull(sort.apply(new int[] {}), name + " should return present empty for []");
            assertArrayEquals(new int[] {0}, sort.apply(new int[] {0}),
                    name + " should return [0] for [0]");
            assertArrayEquals(new int[] {-1}, sort.apply(new int[] {-1}),
                    name + " should return [-1] for [-1]");
        });
    }

    private static void assertHeap(String subject, int[] a, int n) {
        for (int i = 0; i < n; i++) {
            int left = 2 * i + 1;
            int right = left + 1;
            if (left < n) {
                assertTrue(a[i] >= a[left], subject + " should keep parent >= left child at " + i);
            }
            if (right < n) {
                assertTrue(a[i] >= a[right],
                        subject + " should keep parent >= right child at " + i);
            }
        }
    }

    private static void assertSortedSuffix(String subject, int[] a, int n) {
        for (int i = n; i < a.length - 1; i++) {
            assertTrue(a[i] <= a[i + 1], subject + " should keep the suffix sorted at " + i);
        }
        if (n > 0 && n < a.length) {
            for (int i = 0; i < n; i++) {
                assertTrue(a[i] <= a[n], subject + " should keep prefix <= suffix at " + i);
            }
        }
    }

    @Test
    public void heapBuildAndExtractionsKeepInvariants() {
        for (SortCase c : CASES) {
            String subject = "heap on " + c.name();
            int[] original = c.standardInput().clone();
            int[] a = EfficientSort.heapBuild(c.standardInput().clone());
            assertNotNull(a, subject + " should build a present heap");
            assertArrayEquals(Arrays.stream(original).sorted().toArray(),
                    Arrays.stream(a).sorted().toArray(),
                    subject + " should preserve frequencies after build");
            assertHeap(subject + " after build", a, a.length);
            for (int n = a.length; n > 1; n--) {
                int tmp = a[0];
                a[0] = a[n - 1];
                a[n - 1] = tmp;
                int[] result = EfficientSort.siftDown(a, n - 1, 0);
                assertNotNull(result, subject + " should sift down with valid bounds");
                a = result;
                assertHeap(subject + " after extraction " + n, a, n - 1);
                assertSortedSuffix(subject + " after extraction " + n, a, n - 1);
            }
            assertArrayEquals(c.standardOutput(), a, subject + " should end sorted");
        }
    }

    @Test
    public void heapOperationsReturnAbsentForAbsentOrInvalidInput() {
        assertNull(EfficientSort.heapBuild(ABSENT_INPUT), "heapBuild should return absent");
        assertNull(EfficientSort.siftDown(ABSENT_INPUT, 0, 0),
                "siftDown should return absent for absent input");
        assertNull(EfficientSort.siftDown(new int[] {1, 2, 3}, 4, 0),
                "siftDown should return absent when n exceeds the length");
        assertNull(EfficientSort.siftDown(new int[] {1, 2, 3}, 3, 3),
                "siftDown should return absent when root is not below n");
    }

    private static int checkNode(String subject, RedBlackNode node, long low, long high,
            boolean llrb, int[] total) {
        if (node == null) {
            return 1;
        }
        int key = EfficientSort.rbKey(node);
        assertTrue(key > low && key < high, subject + " should keep BST order at key " + key);
        assertTrue(EfficientSort.rbCount(node) > 0, subject + " should keep positive counts");
        total[0] += EfficientSort.rbCount(node);
        RedBlackNode left = EfficientSort.rbLeft(node);
        RedBlackNode right = EfficientSort.rbRight(node);
        if (EfficientSort.rbIsRed(node)) {
            assertFalse(left != null && EfficientSort.rbIsRed(left),
                    subject + " should have no red-red link at key " + key);
            assertFalse(right != null && EfficientSort.rbIsRed(right),
                    subject + " should have no red-red link at key " + key);
        }
        if (llrb) {
            assertFalse(right != null && EfficientSort.rbIsRed(right),
                    subject + " should have no red right link at key " + key);
        }
        int lh = checkNode(subject, left, low, key, llrb, total);
        int rh = checkNode(subject, right, key, high, llrb, total);
        assertEquals(lh, rh, subject + " should keep equal black height at key " + key);
        return lh + (EfficientSort.rbIsRed(node) ? 0 : 1);
    }

    private static void assertTreeInvariants(String subject, RedBlackTree tree, int inserted) {
        RedBlackNode root = EfficientSort.rbRoot(tree);
        if (root == null) {
            assertEquals(0, inserted, subject + " should be empty only before insertions");
            return;
        }
        assertFalse(EfficientSort.rbIsRed(root), subject + " should have a black root");
        int[] total = {0};
        checkNode(subject, root, Long.MIN_VALUE, Long.MAX_VALUE, true, total);
        assertEquals(inserted, total[0], subject + " should have counts summing to insertions");
    }

    @Test
    public void treeKeepsInvariantsAfterEachInsertion() {
        List<int[]> inputs = new java.util.ArrayList<>(Arrays.asList(TREE_INPUTS));
        for (SortCase c : CASES) {
            inputs.add(c.standardInput());
        }
        for (int[] input : inputs) {
            String subject = "tree for " + Arrays.toString(input);
            RedBlackTree tree = EfficientSort.rbEmpty();
            assertNotNull(tree, subject + " should start with a present empty tree");
            assertTreeInvariants(subject + " empty", tree, 0);
            for (int i = 0; i < input.length; i++) {
                tree = EfficientSort.rbInsert(tree, input[i]);
                assertNotNull(tree, subject + " should return a present tree after insert " + i);
                assertTreeInvariants(subject + " after insert " + i, tree, i + 1);
            }
            assertArrayEquals(Arrays.stream(input).sorted().toArray(),
                    EfficientSort.rbToSequence(tree), subject + " should emit in-order");
        }
    }

    @Test
    public void treeCountsDuplicatesInSingleNodes() {
        RedBlackTree tree = EfficientSort.rbEmpty();
        for (int value : new int[] {2, 2, 1, 3, 2}) {
            tree = EfficientSort.rbInsert(tree, value);
        }
        RedBlackNode root = EfficientSort.rbRoot(tree);
        assertNotNull(root, "duplicates tree should have a root");
        assertEquals(2, EfficientSort.rbKey(root), "duplicates tree should be rooted at 2");
        assertEquals(3, EfficientSort.rbCount(root), "duplicates tree should count three 2s");
    }
}
