package heapsort;

import org.junit.jupiter.api.Test;

import java.util.Comparator;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests dels mètodes de la Pau: helpers d'índexs, swap, siftDown i heapify.
 * Els escriu el Toni.
 */
class BinaryHeapTest {

    private static HeapSort.BinaryHeap<Integer> heapOf(Integer[] elements, int heapSize) {
        var heap = new HeapSort.BinaryHeap<>(elements, Comparator.<Integer>naturalOrder());
        heap.heapSize = heapSize;
        return heap;
    }

    @Test
    void swap() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        heap.swap(0, 1);
        assertArrayEquals(new Integer[]{2, 1, 3, 4, 5}, elements);
    }

    @Test
    void left() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        assertEquals(1, heap.left(0));
    }

    @Test
    void right() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        assertEquals(2, heap.right(0));
    }

    @Test
    void parent() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        assertEquals(0, heap.parent(1));
    }

    @Test
    void isRoot() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        assertTrue(heap.isRoot(0));
        assertFalse(heap.isRoot(1));
    }

    @Test
    void hasLeft() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        assertTrue(heap.hasLeft(0));
        assertFalse(heap.hasLeft(2));
    }

    @Test
    void hasRight() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        assertTrue(heap.hasRight(0));
        assertFalse(heap.hasRight(2));
    }

    @Test
    void siftDown() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        heap.siftDown(0);
        assertArrayEquals(new Integer[]{3, 2, 1, 4, 5}, elements);
    }


    @Test
    void heapify() {
        Integer[] elements = {8, 9, 12, 3, 7};
        var heap = heapOf(elements, elements.length);
        heap.heapify();
        assertArrayEquals(new Integer[]{12, 9, 8, 3, 7}, elements);
    }
}
