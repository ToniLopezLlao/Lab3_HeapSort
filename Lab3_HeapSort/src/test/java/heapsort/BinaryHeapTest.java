package heapsort;

import org.junit.jupiter.api.Disabled;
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

    // Exemple de l'enunciat. Treu el @Disabled quan la Pau tingui swap fet.
    @Disabled("Pendent: swap")
    @Test
    void swap() {
        Integer[] elements = {1, 2, 3, 4, 5};
        var heap = heapOf(elements, elements.length);
        heap.swap(0, 1);
        assertArrayEquals(new Integer[]{2, 1, 3, 4, 5}, elements);
    }

    // TODO Toni: left, right, parent, isRoot, hasLeft, hasRight
    // TODO Toni: siftDown -> sense fills, només fill esquerre, fill gran a la dreta,
    //            node que ja està bé, fill fora del heapSize
    // TODO Toni: heapify -> [8, 9, 12, 3, 7] ha de donar [12, 9, 8, 3, 7]
}
