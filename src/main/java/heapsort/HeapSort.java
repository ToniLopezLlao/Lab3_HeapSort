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

        /**
         * Fase 1: heapify. Fase 2: mentre heapSize > 1 -> swap(0, heapSize-1), heapSize--, siftDown(0).
         */
        void heapSort() {
            heapify();
            extractMaxs();
        }

        /**
         * Fase 2: va traient l'arrel del heap i la posa al principi del sufix ordenat.
         */
        void extractMaxs() {
            throw new UnsupportedOperationException("TODO Toni");
        }

        // ===================== PAU =====================

        /**
         * Fase 1: heapSize = elements.length i siftDown de ⌊n/2⌋-1 fins a 0.
         */
        void heapify() {
            heapSize = elements.length;
            int posUltimNodeIntern = (elements.length / 2) - 1;
            for (int i = posUltimNodeIntern; i >= 0; i--) {
                siftDown(i);
            }
        }

        /**
         * Arregla cap avall el node i. Treballa amb heapSize, NO amb elements.length.
         */
        void siftDown(int i) {
            if (hasLeft(i) || hasRight(i)) {
                int left = left(i);
                int right = right(i);
                int bigger;


                // Com que treballem amb elements, no podem comparar dos elements com ho faríem amb
                // integrers (<,!=, etc...). S'ha de fer amb comparator.compare().


                bigger = whoIsBigger(i, left, right);
                if (bigger != i) {
                    if (bigger == left) {
                        swap(i, left);

                    } else if (bigger == right) {
                        swap(i, right);
                    }
                }

            }
        }

        void swap(int i, int j) {
            E temp = elements[i];
            elements[i] = elements[j];
            elements[j] = temp;
        }

        boolean isRoot(int i) {
            return i == 0;
        }

        /**
         * parent retorna l'index de l'element que en estructura d'arbre binari és el pare de elements[i].
         */

        // Toni, fes un test que comprova que parent(left(i)) == parent(right(i)) == i
        int parent(int i) {
            // Precondició: i no pot ser 0.
            return (i - 1) / 2;
        }

        /**
         * left() retorna l'index de l'element que en estructura d'arbre binari és el fill esquerre de elements[i].
         */

        int left(int i) {
            return 2 * i + 1;
        }

        /**
         * right() retorna l'index de l'element que en estructura d'arbre binari és el fill dret de elements[i].
         */

        int right(int i) {
            return 2 * i + 2;
        }

        /**
         * Té fill esquerre dins del heap (és a dir, left(i) < heapSize).
         */
        boolean hasLeft(int i) {
            return left(i) < heapSize;
        }

        /**
         * Té fill dret dins del heap (és a dir, right(i) < heapSize).
         */
        boolean hasRight(int i) {
            return right(i) < heapSize;
        }

        // Funcions auxiliars

        /**
         * Retorna 1, 0 o -1 segons si i és més gran que j.
         */
        boolean isGreaterOrEqual(int i, int j) {
            return comparator.compare(elements[i], elements[j]) >= 0;
        }

        /**
         * Retorna el valor més gran entre i,j i k.
         */
        int whoIsBigger(int i, int j, int k) {
            int bigger = i;

            if (isGreaterOrEqual(j, bigger)) {
                bigger = j;
            }

            if (isGreaterOrEqual(k, bigger)) {
                bigger = k;
            }
            return bigger;
        }
    }
}
