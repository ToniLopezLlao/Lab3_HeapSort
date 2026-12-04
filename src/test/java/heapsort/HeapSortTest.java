package heapsort;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests de la fase 2 (extractMaxs) i dels dos sort.
 * Els escriu la Pau.
 */
class HeapSortTest {

    // Treu el @Disabled quan heapify i extractMaxs estiguin fets.
    @Disabled("Pendent: heapify i extractMaxs")
    @Test
    void emptyArrayIsSorted() {
        Integer[] elements = {};
        HeapSort.sort(elements);
        assertArrayEquals(new Integer[]{}, elements);
    }

    // TODO Pau: extractMaxs a partir d'un heap ja fet (p. ex. [12, 9, 8, 3, 7])
    // TODO Pau: sort -> 1 element, repetits, ja ordenat, ordenat al revés,
    //           aleatoris vs Arrays.sort, Strings, comparador propi (ordre invers)
}
