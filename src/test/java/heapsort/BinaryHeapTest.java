package heapsort;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests dels mètodes de BinaryHeap: helpers d'índexs, swap, siftDown, heapify
 * i els helpers de comparació (isGreaterOrEqual, whoIsBigger).
 */
class BinaryHeapTest {

    /** Crea un heap sobre l'array donat amb ordre natural i el heapSize indicat. */
    private static HeapSort.BinaryHeap<Integer> heapOf(Integer[] elements, int heapSize) {
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());
        heap.heapSize = heapSize;
        return heap;
    }

    /** Heap de mida n on tot l'array forma part del heap (pels tests d'índexs no importen els valors). */
    private static HeapSort.BinaryHeap<Integer> heapOfSize(int n) {
        Integer[] elements = new Integer[n];
        Arrays.fill(elements, 0);
        return heapOf(elements, n);
    }

    /**
     * Comprova la propietat de max-heap amb les fórmules d'índexs escrites a mà,
     * per no dependre dels mètodes que estem testejant.
     */
    private static void assertIsMaxHeap(Integer[] elements, int heapSize) {
        for (int i = 0; i < heapSize; i++) {
            int l = 2 * i + 1;
            int r = 2 * i + 2;
            if (l < heapSize) {
                assertTrue(elements[i] >= elements[l],
                        "elements[" + i + "]=" + elements[i] + " < fill esquerre " + elements[l]);
            }
            if (r < heapSize) {
                assertTrue(elements[i] >= elements[r],
                        "elements[" + i + "]=" + elements[i] + " < fill dret " + elements[r]);
            }
        }
    }

    // ===================== swap =====================

    @Test
    void swap() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        heap.swap(0, 1);
        assertArrayEquals(new Integer[]{2, 1, 3, 4, 5}, elements);
    }

    @Test
    void swapSamePositionDoesNothing() {
        Integer[] elements = {1, 2, 3};
        var heap = heapOf(elements, elements.length);
        heap.swap(1, 1);
        assertArrayEquals(new Integer[]{1, 2, 3}, elements);
    }

    // ===================== Helpers d'índexs =====================
    // Es proven diversos nodes: amb només i = 0, fórmules incorrectes com
    // i + 1 (left) o i - 1 (parent) també passarien.

    @Test
    void left() {
        var heap = heapOfSize(10);
        assertEquals(1, heap.left(0));
        assertEquals(3, heap.left(1));
        assertEquals(5, heap.left(2));
        assertEquals(7, heap.left(3));
    }

    @Test
    void right() {
        var heap = heapOfSize(10);
        assertEquals(2, heap.right(0));
        assertEquals(4, heap.right(1));
        assertEquals(6, heap.right(2));
        assertEquals(8, heap.right(3));
    }

    @Test
    void parent() {
        var heap = heapOfSize(10);
        assertEquals(0, heap.parent(1));
        assertEquals(0, heap.parent(2));
        assertEquals(1, heap.parent(3));
        assertEquals(1, heap.parent(4));   // fill dret: el truncament ha de donar el mateix pare
        assertEquals(2, heap.parent(5));
        assertEquals(2, heap.parent(6));
    }

    @Test
    void parentIsInverseOfLeftAndRight() {
        var heap = heapOfSize(50);
        for (int i = 0; i < 20; i++) {
            assertEquals(i, heap.parent(heap.left(i)), "parent(left(" + i + "))");
            assertEquals(i, heap.parent(heap.right(i)), "parent(right(" + i + "))");
        }
    }

    @Test
    void isRoot() {
        var heap = heapOfSize(5);
        assertTrue(heap.isRoot(0));
        assertFalse(heap.isRoot(1));
        assertFalse(heap.isRoot(2));
        assertFalse(heap.isRoot(4));
    }

    @Test
    void hasLeft() {
        var heap = heapOfSize(5);              // índexs 0..4
        assertTrue(heap.hasLeft(0));           // left = 1
        assertTrue(heap.hasLeft(1));           // left = 3
        assertFalse(heap.hasLeft(2));          // left = 5 == heapSize (frontera)
        assertFalse(heap.hasLeft(4));          // fulla
    }

    @Test
    void hasRight() {
        var heap = heapOfSize(5);
        assertTrue(heap.hasRight(0));          // right = 2
        assertTrue(heap.hasRight(1));          // right = 4 == heapSize - 1 (frontera)
        assertFalse(heap.hasRight(2));         // right = 6
    }

    @Test
    void nodeWithOnlyLeftChild() {
        var heap = heapOfSize(4);              // índexs 0..3
        assertTrue(heap.hasLeft(1));           // left = 3
        assertFalse(heap.hasRight(1));         // right = 4 == heapSize
    }

    @Test
    void hasLeftAndHasRightUseHeapSizeNotArrayLength() {
        // L'array té 5 posicions, però només les 2 primeres són heap (la resta és el sufix ordenat).
        var heap = heapOf(new Integer[]{1, 2, 3, 4, 5}, 2);
        assertTrue(heap.hasLeft(0));           // left = 1 < 2
        assertFalse(heap.hasRight(0));         // right = 2: existeix a l'array però és fora del heap
        assertFalse(heap.hasLeft(1));          // left = 3: també fora del heap
    }

    @Test
    void emptyHeapHasNoChildren() {
        var heap = heapOf(new Integer[]{1, 2, 3}, 0);
        assertFalse(heap.hasLeft(0));
        assertFalse(heap.hasRight(0));
    }

    // ===================== siftDown =====================

    @Test
    void siftDownLeafDoesNothing() {
        Integer[] elements = {5, 3, 8};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(1);
        heap.siftDown(2);
        assertArrayEquals(new Integer[]{5, 3, 8}, elements);
    }

    @Test
    void siftDownOnlyLeftChildBigger() {
        Integer[] elements = {1, 5};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{5, 1}, elements);
    }

    @Test
    void siftDownOnlyLeftChildSmaller() {
        Integer[] elements = {5, 1};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{5, 1}, elements);
    }

    @Test
    void siftDownBiggerChildOnTheRight() {
        Integer[] elements = {1, 5, 9};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{9, 5, 1}, elements);
    }

    @Test
    void siftDownBiggerChildOnTheLeft() {
        Integer[] elements = {1, 9, 5};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{9, 1, 5}, elements);
    }

    @Test
    void siftDownNodeAlreadyInPlace() {
        Integer[] elements = {9, 5, 7};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{9, 5, 7}, elements);
    }

    @Test
    void siftDownEqualToChildrenDoesNotSwap() {
        Integer[] elements = {5, 5, 5};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{5, 5, 5}, elements);
    }

    @Test
    void siftDownIgnoresRightChildOutsideHeap() {
        // El 9 és al sufix (posició 2 >= heapSize): no pot tornar a pujar.
        Integer[] elements = {1, 5, 9};
        var heap = heapOf(elements, 2);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{5, 1, 9}, elements);
    }

    @Test
    void siftDownIgnoresBothChildrenOutsideHeap() {
        Integer[] elements = {1, 5, 9};
        var heap = heapOf(elements, 1);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{1, 5, 9}, elements);
    }

    @Test
    void siftDownExampleFromStatement() {
        // Exemple "Eliminar l'arrel" de l'enunciat: amb l'1 a l'arrel,
        // pugen successivament el 14, el 8 i el 4.
        Integer[] elements = {1, 14, 10, 8, 7, 9, 3, 2, 4};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{14, 8, 10, 4, 7, 9, 3, 2, 1}, elements);
    }

    @Test
    void siftDownOnInternalNodeOnlyTouchesItsSubtree() {
        Integer[] elements = {9, 1, 8, 5, 4};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(1);
        assertArrayEquals(new Integer[]{9, 5, 8, 1, 4}, elements);
    }

    @Test
    void siftDownUsesTheComparator() {
        // Amb l'ordre invers, el "més gran" és el més petit: es comporta com un min-heap.
        Integer[] elements = {9, 1, 5};
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>reverseOrder());
        heap.heapSize = elements.length;
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{1, 9, 5}, elements);
    }

    // ===================== heapify =====================

    @Test
    void heapifyExampleFromStatement() {
        Integer[] elements = {8, 9, 12, 3, 7};
        var heap = heapOf(elements, 0);        // com el constructor: heapSize comença a 0
        heap.heapify();
        assertArrayEquals(new Integer[]{12, 9, 8, 3, 7}, elements);
        assertEquals(elements.length, heap.heapSize);
    }

    @Test
    void heapifyEmptyArray() {
        Integer[] elements = {};
        var heap = heapOf(elements, 0);
        heap.heapify();
        assertArrayEquals(new Integer[]{}, elements);
        assertEquals(0, heap.heapSize);
    }

    @Test
    void heapifySingleElement() {
        Integer[] elements = {7};
        var heap = heapOf(elements, 0);
        heap.heapify();
        assertArrayEquals(new Integer[]{7}, elements);
        assertEquals(1, heap.heapSize);
    }

    @Test
    void heapifyAlreadyHeapDoesNotChange() {
        Integer[] elements = {14, 8, 10, 4, 7, 9, 3, 2, 1};
        var heap = heapOf(elements, 0);
        heap.heapify();
        assertArrayEquals(new Integer[]{14, 8, 10, 4, 7, 9, 3, 2, 1}, elements);
    }

    @Test
    void heapifyAscendingArrayBuildsValidHeap() {
        // Cas pitjor per a heapify: cada node intern ha de baixar.
        Integer[] elements = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        var heap = heapOf(elements, 0);
        heap.heapify();
        assertIsMaxHeap(elements, heap.heapSize);
        assertEquals(10, elements[0]);
        Integer[] sorted = elements.clone();
        Arrays.sort(sorted);
        assertArrayEquals(new Integer[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, sorted);   // no perd ni duplica
    }

    @Test
    void heapifyWithDuplicatesBuildsValidHeap() {
        Integer[] elements = {3, 1, 3, 2, 3, 1, 2};
        var heap = heapOf(elements, 0);
        heap.heapify();
        assertIsMaxHeap(elements, heap.heapSize);
        assertEquals(3, elements[0]);
    }

    // ===================== isGreaterOrEqual =====================

    @Test
    void isGreaterOrEqual() {
        var heap = heapOf(new Integer[]{7, 3, 7}, 3);
        assertTrue(heap.isGreaterOrEqual(0, 1));   // 7 > 3
        assertFalse(heap.isGreaterOrEqual(1, 0));  // 3 < 7
        assertTrue(heap.isGreaterOrEqual(0, 2));   // 7 == 7
        assertTrue(heap.isGreaterOrEqual(2, 0));   // 7 == 7
    }

    @Test
    void isGreaterOrEqualUsesTheComparator() {
        var heap = new HeapSort.BinaryHeap<>(new Integer[]{7, 3}, Comparator.<Integer>reverseOrder());
        heap.heapSize = 2;
        assertFalse(heap.isGreaterOrEqual(0, 1));  // en ordre invers, 7 "és més petit" que 3
        assertTrue(heap.isGreaterOrEqual(1, 0));
    }

    // ===================== whoIsBigger =====================

    @Test
    void whoIsBiggerEachPositionCanWin() {
        assertEquals(0, heapOf(new Integer[]{9, 1, 5}, 3).whoIsBigger(0, 1, 2));
        assertEquals(1, heapOf(new Integer[]{1, 9, 5}, 3).whoIsBigger(0, 1, 2));
        assertEquals(2, heapOf(new Integer[]{1, 5, 9}, 3).whoIsBigger(0, 1, 2));
    }

    @Test
    void whoIsBiggerTiesKeepTheFirstIndex() {
        // En cas d'empat, guanya el primer en l'ordre i, j, k.
        assertEquals(0, heapOf(new Integer[]{9, 9, 1}, 3).whoIsBigger(0, 1, 2));   // i == j
        assertEquals(0, heapOf(new Integer[]{9, 1, 9}, 3).whoIsBigger(0, 1, 2));   // i == k
        assertEquals(1, heapOf(new Integer[]{1, 9, 9}, 3).whoIsBigger(0, 1, 2));   // j == k
        assertEquals(0, heapOf(new Integer[]{5, 5, 5}, 3).whoIsBigger(0, 1, 2));   // tots iguals
    }
}
