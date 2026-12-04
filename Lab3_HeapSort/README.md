# Lab 3 – HeapSort

Estructures de Dades 2026-2027 · Toni i Pau

## Obrir el projecte
IntelliJ → File → Open → selecciona aquesta carpeta (la del `pom.xml`). Java 21.

## Repartiment
- **Pau:** helpers d'índexs, `swap`, `siftDown`, `heapify` + tests de la fase 2 i dels `sort` (`HeapSortTest`).
- **Toni:** fase 2 (`extractMaxs`), els dos `sort` + tests de helpers, `swap`, `siftDown` i `heapify` (`BinaryHeapTest`).
- **Informe:** en creu (cadascú explica la part que no ha programat). Apunteu l'ús de la IA a `ia.md`.

## Acords
1. Signatures: `void swap(int i, int j)` i `void siftDown(int i)`.
2. `siftDown` treballa amb `heapSize`, no amb `elements.length`. `heapify` posa `heapSize = n` abans dels `siftDown`.
3. Fase 2: mentre `heapSize > 1` → `swap(0, heapSize - 1)`, `heapSize--`, `siftDown(0)`.

## Com treballar
Cadascú a la seva branca (`pau`, `toni`) i Pull Request a `main`.
Cadascú només toca els mètodes marcats amb el seu nom, així no hi ha conflictes.
