package heapsort;

import java.util.Comparator;

public class HeapSort {

    // ===================== TONI =====================

    public static <E> void sort(E[] elements, Comparator<? super E> cmp) {
        new BinaryHeap<>(elements, cmp).heapSort();
    }

    public static <E extends Comparable<? super E>> void sort(E[] elements) {
        sort(elements, Comparator.naturalOrder());
    }

    static class BinaryHeap<E> {

        final E[] elements;
        final Comparator<? super E> comparator;
        int heapSize;

        BinaryHeap(E[] elements, Comparator<? super E> comparator) {
            this.elements = elements;
            this.comparator = comparator;
            this.heapSize = 0;
        }

        // ===================== TONI =====================

        /** Fase 1: heapify. Fase 2: mentre heapSize > 1 -> swap(0, heapSize-1), heapSize--, siftDown(0). */
        void heapSort() {
            heapify();
            extractMaxs();
        }

        /** Fase 2: va traient l'arrel del heap i la posa al principi del sufix ordenat. */
        void extractMaxs() {
            while (heapSize > 1) {
                swap(0, heapSize - 1);
                heapSize--;
                siftDown(0);
            }
        }

        // ===================== PAU =====================

        /** Fase 1: heapSize = elements.length i siftDown de ⌊n/2⌋-1 fins a 0. */
        void heapify() {
            throw new UnsupportedOperationException("TODO Pau");
        }

        /** Arregla cap avall el node i. Treballa amb heapSize, NO amb elements.length. */
        void siftDown(int i) {
            throw new UnsupportedOperationException("TODO Pau");
        }

        void swap(int i, int j) {
            throw new UnsupportedOperationException("TODO Pau");
        }

        boolean isRoot(int i) {
            throw new UnsupportedOperationException("TODO Pau");
        }

        int parent(int i) {
            throw new UnsupportedOperationException("TODO Pau");
        }

        int left(int i) {
            throw new UnsupportedOperationException("TODO Pau");
        }

        int right(int i) {
            throw new UnsupportedOperationException("TODO Pau");
        }

        /** Té fill esquerre dins del heap (és a dir, left(i) < heapSize). */
        boolean hasLeft(int i) {
            throw new UnsupportedOperationException("TODO Pau");
        }

        /** Té fill dret dins del heap (és a dir, right(i) < heapSize). */
        boolean hasRight(int i) {
            throw new UnsupportedOperationException("TODO Pau");
        }
    }
}
