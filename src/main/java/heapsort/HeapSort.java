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
            while (heapSize > 1) {
                swap(0, heapSize - 1);
                heapSize--;
                siftDown(0);
            }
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
         * Arregla cap avall el node i. Treballa amb heapSize, NO amb elements.length. Si ha fet un canvi (amb swap()),
         * ha de recursivament arreglar tot el subarbre on ha fet el canvi, fins que tot el heap modificat sigui correcte.
         */
        void siftDown(int i) {
            int bigger;
            int leftChild = left(i);

            if (hasLeft(i)) {
                //Per com funciona un arbre binari, si hi ha fill dret, hi ha fill esquerre.
                //Llavors per determinar si un node té algun fill només em fa falta preguntar-me si
                //aquest té un fill esquerre, ja que la taula de veritat de hasLeft(i) || hasRight(i) i
                // hasLeft(i) sortiria igual menys en el cas que només hi hagués un fill dret, però això és impossible.

                if (hasRight(i)) {
                    int rightChild = right(i);
                    bigger = whoIsBigger(i, leftChild, rightChild);


                } else {

                    // Com que treballem amb elements, no podem comparar dos elements com ho faríem amb
                    // int (<,!=, etc...). S'ha de fer amb comparator.compare().
                    if (isGreaterOrEqual(i, leftChild)) {
                        bigger = i;
                    } else {
                        bigger = leftChild;
                    }
                }
                if (bigger != i) {
                    swap(i, bigger);
                    siftDown(bigger);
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
         * parent() retorna l'index de l'element que en estructura d'arbre binari és el pare de elements[i].
         * Precondició: i no pot ser 0.
         */

        // Toni, fes un test que comprova que parent(left(i)) == i,  parent(right(i)) == i
        int parent(int i) {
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
         * Retorna true si elements[i] és més gran o igual que elements[j]
         */
        boolean isGreaterOrEqual(int i, int j) {
            return comparator.compare(elements[i], elements[j]) >= 0;
        }

        /**
         * Retorna l'índex (i, j o k) de l'element més gran entre
         * elements[i], elements[j] i elements[k].
         * En cas d'empat, retorna l'índex d'un dels empatats, amb ordre i, j, k.
         * Precondició: i, j i k han de ser dins del heap.
         */
        int whoIsBigger(int i, int j, int k) {
            int bigger = i;

            if (!isGreaterOrEqual(bigger, j)) {
                bigger = j;
            }

            if (!isGreaterOrEqual(bigger, k)) {
                bigger = k;
            }
            return bigger;
        }
    }
}
