# Efficient Sort — Java

Implementación de la especificación [08_Efficient_Sort](https://yorche3.github.io/programming_languages/core/algorithms/08_Efficient_Sort/) en **Java**, con un enfoque manual y minimalista.

**ES:** Implementa `quickSort`, `mergeSort`, `heapSort` y `redBlackTreeSort` sobre `int[]` desde cero, incluyendo un nodo y árbol LLRB 2-3 propios (`RedBlackNode` y `RedBlackTree`) y una superficie mínima de inspección (Vía B) para verificar invariantes. Se construye y prueba con **Maven** y **JUnit 5 (Jupiter)**.

**EN:** Implements `quickSort`, `mergeSort`, `heapSort`, and `redBlackTreeSort` over `int[]` from scratch, including an own LLRB 2-3 node and tree (`RedBlackNode` and `RedBlackTree`) and a minimal inspection surface (Path B) to verify invariants. Built and tested with **Maven** and **JUnit 5 (Jupiter)**.

---

## 📂 Archivos y estructura / Files & Structure

| Archivo / Directory | Propósito / Purpose |
|---|---|
| [`src/main/java/efficient_sort/EfficientSort.java`](src/main/java/efficient_sort/EfficientSort.java) | Clase `EfficientSort` con los 4 algoritmos, `RedBlackTree`, `RedBlackNode` y helpers de inspección / `EfficientSort` class with the 4 algorithms, `RedBlackTree`, `RedBlackNode`, and inspection helpers |
| [`src/test/java/efficient_sort/EfficientSortTest.java`](src/test/java/efficient_sort/EfficientSortTest.java) | Suite JUnit 5 (11 pruebas que cubren ordenamiento, propiedad, ausencia e invariantes) / JUnit 5 suite (11 tests covering sorting, ownership, absence, and invariants) |
| [`pom.xml`](pom.xml) | Configuración Maven (Java 25, JUnit Jupiter 5.11.3, Surefire 3.5.2) / Maven build configuration (Java 25, JUnit Jupiter 5.11.3, Surefire 3.5.2) |
| [`.gitignore`](.gitignore) | Archivos generados excluidos (`target/`) / Ignored generated files (`target/`) |

**Nota de desviación / Deviation note:**

**ES:** La especificación propone `src/efficient_sort.ext` y `test/` con `run_tests.ext`. Este módulo usa el layout estándar de Maven (`src/main/java/efficient_sort/` y `src/test/java/efficient_sort/`), siguiendo el mismo patrón que [`data_structures_basics`](../data_structures_basics/) y [`numbers`](../../foundations/numbers/), y prescinde de `run_tests`: `mvn test` descubre y ejecuta la suite automáticamente.

**EN:** The specification proposes `src/efficient_sort.ext` and `test/` with `run_tests.ext`. This module uses the standard Maven layout (`src/main/java/efficient_sort/` and `src/test/java/efficient_sort/`), following the same pattern as [`data_structures_basics`](../data_structures_basics/) and [`numbers`](../../foundations/numbers/), and omits `run_tests`: `mvn test` discovers and runs the suite automatically.

## 🛠️ Enfoque y construcción / Approach & Build

**ES:** Proyecto Maven creado manualmente sin comandos de inicialización automáticos, siguiendo la forma de [`data_structures_basics`](../data_structures_basics/) (layout Maven, JUnit 5 y API pública en clase final sin `interface` adicional, ya que hay una sola implementación por algoritmo). No importa `java.util` ni módulos anteriores en el código fuente; todas las comparaciones, particiones, fusiones, operaciones de montículo y rotaciones LLRB se implementan manualmente.

**EN:** Maven project created manually without automatic initialization commands, following the form of [`data_structures_basics`](../data_structures_basics/) (Maven layout, JUnit 5, and public API in a final class without an extra `interface`, as there is a single implementation per algorithm). No `java.util` collections or previous modules are imported in main source code; all comparisons, partitions, merges, heap operations, and LLRB rotations are implemented manually.

## 📄 Configuración clave / Key Configuration

| Archivo / File | Contenido / Contents |
|---|---|
| [`pom.xml`](pom.xml) | `maven.compiler.release` = `25`; `project.build.sourceEncoding` = `UTF-8`; dependencia de test `org.junit.jupiter:junit-jupiter` `5.11.3`; plugin `maven-surefire-plugin` `3.5.2` / `maven.compiler.release` = `25`; `project.build.sourceEncoding` = `UTF-8`; test dependency `org.junit.jupiter:junit-jupiter` `5.11.3`; `maven-surefire-plugin` `3.5.2` plugin |

## 🚀 Compilación y ejecución / Build & Run

```bash
javac -Xlint:all -d /tmp/efficient_sort_lint_check src/main/java/efficient_sort/EfficientSort.java && rm -rf /tmp/efficient_sort_lint_check
mvn -B clean test
```

**ES:** El módulo es una biblioteca sin método `main()`, por lo que la ejecución se realiza mediante la suite JUnit 5 con Maven. `javac -Xlint:all` termina con código 0 y sin advertencias.

**EN:** The module is a library without a `main()` method, so execution is performed through the JUnit 5 suite via Maven. `javac -Xlint:all` exits with code 0 and zero warnings.

**Salida real / Actual output:**

```text
[INFO] Scanning for projects...
[INFO] 
[INFO] --------------< com.programminglanguages:efficient_sort >---------------
[INFO] Building efficient_sort 1.0.0
[INFO]   from pom.xml
[INFO] --------------------------------[ jar ]---------------------------------
[INFO] 
[INFO] --- clean:3.2.0:clean (default-clean) @ efficient_sort ---
[INFO] Deleting ~/programming_languages/java/core/algorithms/efficient_sort/target
[INFO] 
[INFO] --- resources:3.4.0:resources (default-resources) @ efficient_sort ---
[INFO] skip non existing resourceDirectory ~/programming_languages/java/core/algorithms/efficient_sort/src/main/resources
[INFO] 
[INFO] --- compiler:3.15.0:compile (default-compile) @ efficient_sort ---
[INFO] Recompiling the module because of changed source code.
[INFO] Compiling 1 source file with javac [debug release 25] to target/classes
[INFO] 
[INFO] --- resources:3.4.0:testResources (default-testResources) @ efficient_sort ---
[INFO] skip non existing resourceDirectory ~/programming_languages/java/core/algorithms/efficient_sort/src/test/resources
[INFO] 
[INFO] --- compiler:3.15.0:testCompile (default-testCompile) @ efficient_sort ---
[INFO] Recompiling the module because of changed dependency.
[INFO] Compiling 1 source file with javac [debug release 25] to target/test-classes
[INFO] 
[INFO] --- surefire:3.5.2:test (default-test) @ efficient_sort ---
[INFO] Using auto detected provider org.apache.maven.surefire.junitplatform.JUnitPlatformProvider
[INFO] 
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running efficient_sort.EfficientSortTest
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0, Time elapsed: 0.059 s -- in efficient_sort.EfficientSortTest
[INFO] 
[INFO] Results:
[INFO] 
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
[INFO] 
[INFO] ------------------------------------------------------------------------
[INFO] BUILD SUCCESS
[INFO] ------------------------------------------------------------------------
[INFO] Total time:  1.357 s
[INFO] Finished at: 2026-12-11T18:49:24-06:00
[INFO] ------------------------------------------------------------------------
```

## 🧠 Algoritmos y operaciones / Algorithms & Operations

| Operación / Operation | Entrada → salida / Input → output | Complejidad / Complexity | Notas / Notes |
|---|---|---|---|
| `quickSort(arr)` | `int[] → int[]` | $O(n \log n)$ promedio / average, $O(n^2)$ peor / worst; pila $O(\log n)$ | Hoare con pivote central, recursión sobre partición menor; *in-place*, devuelve la misma referencia (`null` si entrada `null`) / Hoare with middle pivot, recurses on smaller partition; in-place, returns same reference (`null` if input `null`) |
| `mergeSort(arr)` | `int[] → int[]` | $O(n \log n)$ en todos los casos / all cases; aux $O(n)$ | Top-down con copias de subarreglos y fusión estable (`<=`); preserva entrada y devuelve nuevo `int[]` incluso para longitud $\le 1$ / Top-down with subarray copies and stable merge (`<=`); preserves input and returns new `int[]` even for length $\le 1$ |
| `heapSort(arr)` | `int[] → int[]` | $O(n \log n)$ peor / worst; aux $O(1)$ | Max-heap plano sobre `int[]` con `heapBuild` $O(n)$ y `siftDownImpl` iterativo; *in-place*, devuelve la misma referencia / Flat max-heap over `int[]` with $O(n)$ `heapBuild` and iterative `siftDownImpl`; in-place, returns same reference |
| `redBlackTreeSort(arr)` | `int[] → int[]` | $O(n \log(d + 1))$ inserción + $\Theta(n)$ emisión; aux $O(n)$ | LLRB 2-3 con `RedBlackNode` (`key`, `count`, `red`, `left`, `right`); preserva entrada y devuelve nuevo `int[]` preasignado / LLRB 2-3 with `RedBlackNode` (`key`, `count`, `red`, `left`, `right`); preserves input and returns new preallocated `int[]` |
| `heapBuild(arr)` / `siftDown(arr, n, root)` | `int[] → int[]` / `(int[], int, int) → int[]` | $O(n)$ / $O(\log n)$ | Superficie de prueba (Vía B); `siftDown` valida `0 <= root < n <= arr.length` y devuelve `null` sin mutar ante invalidez / Test surface (Path B); `siftDown` checks `0 <= root < n <= arr.length` and returns `null` without mutating if invalid |
| `rbEmpty()` / `rbInsert(tree, v)` / `rbToSequence(tree)` / inspectores | `→ RedBlackTree` / `(RedBlackTree, int) → RedBlackTree` / `RedBlackTree → int[]` | $O(1)$ / $O(\log(d + 1))$ / $\Theta(n)$ | Superficie de prueba (Vía B) de solo lectura (`rbRoot`, `rbKey`, `rbCount`, `rbIsRed`, `rbLeft`, `rbRight`); `null` ante árbol ausente / Test surface (Path B) with read-only inspectors (`rbRoot`, `rbKey`, `rbCount`, `rbIsRed`, `rbLeft`, `rbRight`); `null` on absent tree |

### Fundamento y ejemplos razonados / Theoretical basis and worked examples

**1. `quickSort` (Hoare con pivote central / Hoare with middle pivot)**
- **ES:** *Idea e invariante:* elige el pivote en el índice central `low + ((high - low) >> 1)` y particiona el rango `[low, high]` de modo que la región izquierda contenga valores `<= pivot` y la derecha valores `>= pivot`. Tras cada intercambio avanzan `i` y `j`, evitando bucles infinitos con duplicados. *Terminación y coste:* como `low <= p < high`, ambos subrangos `[low, p]` y `[p + 1, high]` son estrictamente menores que `[low, high]`. Recurrir sobre la partición más pequeña e iterar la mayor garantiza pila $O(\log n)$ en el peor caso; el tiempo es $O(n \log n)$ promedio y $O(n^2)$ peor caso. *Propiedad:* ordena *in-place* sobre `int[]`.
  *Ejemplo (`[2, 3, 1]`):* `low=0, high=2`, pivote en índice `1` es `3`. `i` se detiene en `1` (`3 >= 3`), `j` en `2` (`1 <= 3`). Se intercambian → `[2, 1, 3]`, `i=2, j=1`. Al cruzarse (`i >= j`), devuelve frontera `p = 1`. Queda `[2, 1 | 3]`; `[2, 1]` se ordena a `[1, 2]` y `[3]` es trivial → `[1, 2, 3]`.
- **EN:** *Idea & invariant:* picks the middle-index pivot `low + ((high - low) >> 1)` and partitions `[low, high]` so the left region holds values `<= pivot` and the right holds `>= pivot`. Both `i` and `j` advance after each swap, preventing stalls on duplicates. *Termination & cost:* since `low <= p < high`, both `[low, p]` and `[p + 1, high]` are strictly smaller than `[low, high]`. Recursing on the smaller partition and iterating on the larger bounds stack space to $O(\log n)$ worst-case; time is $O(n \log n)$ average and $O(n^2)$ worst-case. *Ownership:* sorts in-place on `int[]`.
  *Example (`[2, 3, 1]`):* `low=0, high=2`, middle pivot at index `1` is `3`. `i` stops at `1` (`3 >= 3`), `j` at `2` (`1 <= 3`). Swapping yields `[2, 1, 3]`, `i=2, j=1`. Since `i >= j`, boundary `p = 1` is returned. `[2, 1]` recurses to `[1, 2]` and `[3]` is base case → `[1, 2, 3]`.

**2. `mergeSort` (División recursiva y fusión estable / Recursive halving and stable merge)**
- **ES:** *Idea e invariante:* divide el arreglo por la mitad hasta alcanzar arreglos de longitud $\le 1$ (que se clonan para no compartir referencia con la entrada) y fusiona dos subsecuencias ya ordenadas manteniendo en `result[0..k)` los elementos consumidos en orden ascendente. Elegir `left[i] <= right[j]` conserva el orden relativo de iguales (estabilidad). *Terminación y coste:* cada nivel divide el tamaño a la mitad ($\lceil \log_2 n \rceil$ niveles) y la fusión recorre linealmente ambos subarreglos, dando $O(n \log n)$ en todos los casos y $O(n)$ de memoria auxiliar. *Propiedad:* devuelve un nuevo `int[]` sin mutar la entrada.
  *Ejemplo (`[4, 1, 3, 2]`):* se divide en `[4, 1]` y `[3, 2]`, que producen `[1, 4]` y `[2, 3]`. Al fusionar cabezas: `1 < 2` → `1`; `4 > 2` → `2`; `4 > 3` → `3`; resta `4` → `[1, 2, 3, 4]`.
- **EN:** *Idea & invariant:* halves the array down to length $\le 1$ (cloning base arrays so output never aliases input) and merges two already-sorted halves while keeping `result[0..k)` sorted with consumed elements. Choosing `left[i] <= right[j]` preserves relative order on ties (stability). *Termination & cost:* halving produces $\lceil \log_2 n \rceil$ levels and each level merges in linear time, yielding $O(n \log n)$ in all cases and $O(n)$ auxiliary space. *Ownership:* returns a fresh `int[]` preserving input.
  *Example (`[4, 1, 3, 2]`):* splits into `[4, 1]` and `[3, 2]`, yielding `[1, 4]` and `[2, 3]`. Merging heads chooses `1`, `2`, `3`, then remaining `4` → `[1, 2, 3, 4]`.

**3. `heapSort` (Max-heap plano implícito / Flat implicit max-heap)**
- **ES:** *Idea e invariante:* representa un árbol binario completo en `int[]` con hijos `2i + 1` y `2i + 2` (acceso $O(1)$ sin objetos nodo). `heapBuild` construye el max-heap desde el último padre `(n >> 1) - 1` hacia `0` en $O(n)$. En la fase de extracción se mantiene la invariante: prefijo `[0, end)` es max-heap, sufijo `[end, n)` está ordenado y todo elemento del prefijo es $\le$ todo elemento del sufijo. *Terminación y coste:* `siftDownImpl` desciende hacia el hijo mayor hasta restaurar `padre >= hijos` o llegar a una hoja en $O(\log n)$; `n - 1` extracciones dan $O(n \log n)$ peor caso con $O(1)$ memoria auxiliar. *Propiedad:* *in-place*.
  *Ejemplo (`[2, 1, 3]`):* `heapBuild` parte de `i = 0` (`2`), hijo mayor es `3` (índice `2`), intercambia → `[3, 1, 2]`. Extracción 1: intercambia raíz `3` con índice `2` → `[2, 1 | 3]`, `siftDown(2, 0)` mantiene `[2, 1]`. Extracción 2: intercambia `2` con `1` → `[1 | 2, 3]` → `[1, 2, 3]`.
- **EN:** *Idea & invariant:* stores a complete binary tree implicitly in `int[]` with children `2i + 1` and `2i + 2` ($O(1)$ access, no node objects). `heapBuild` builds the max-heap bottom-up from `(n >> 1) - 1` to `0` in $O(n)$. Extraction maintains: prefix `[0, end)` is a max-heap, suffix `[end, n)` is sorted, and every prefix value is $\le$ every suffix value. *Termination & cost:* `siftDownImpl` swaps with the larger child until `parent >= children` or a leaf is reached in $O(\log n)$; `n - 1` extractions give $O(n \log n)$ worst-case time and $O(1)$ auxiliary space. *Ownership:* in-place.
  *Example (`[2, 1, 3]`):* `heapBuild` at `i = 0` (`2`) swaps with larger child `3` → `[3, 1, 2]`. Extraction 1: swap `3` with index `2` → `[2, 1 | 3]`. Extraction 2: swap `2` with `1` → `[1, 2, 3]`.

**4. `redBlackTreeSort` (LLRB 2-3 con contador / Counted LLRB 2-3)**
- **ES:** *Idea e invariante:* inserta cada entero en un árbol LLRB 2-3 propio (`RedBlackNode` con `key`, `count`, `red`, `left`, `right`). Las claves repetidas incrementan `count` en lugar de crear nodos, por lo que hay $O(d)$ nodos para $d$ claves distintas. Tras cada inserción se reparan enlaces rojos derechos (`llrbRotateLeft`), dos rojos izquierdos seguidos (`llrbRotateRight`) y nodos con ambos hijos rojos (`llrbFlipColors`), pintando siempre la raíz de negro (`blacken`). Esto mantiene orden ABB, altura negra uniforme y altura total $O(\log(d + 1))$. *Terminación y coste:* $n$ inserciones cuestan $O(n \log(d + 1))$ y el recorrido in-order preasigna `totalCount(root)` y emite cada clave `count` veces en $\Theta(n)$. *Propiedad:* devuelve un nuevo `int[]` sin mutar la entrada.
  *Ejemplo (`[2, 2, 1, 3]`):* insertar `2` crea raíz negra `(2, count=1)`; otro `2` sube a `count=2`; `1` entra como hijo izquierdo rojo; `3` entra como hijo derecho rojo y `llrbFlipColors` vuelve ambos hijos negros y la raíz roja, que `blacken` pinta de negro. In-order emite `1, 2, 2, 3`.
- **EN:** *Idea & invariant:* inserts each integer into an own LLRB 2-3 tree (`RedBlackNode` with `key`, `count`, `red`, `left`, `right`). Duplicate keys increment `count` instead of allocating new nodes, keeping $O(d)$ nodes for $d$ distinct keys. After each insertion, right-leaning red links (`llrbRotateLeft`), consecutive left red links (`llrbRotateRight`), and two red children (`llrbFlipColors`) are repaired, and the root is blackened (`blacken`). This preserves BST order, equal black height, and $O(\log(d + 1))$ height. *Termination & cost:* $n$ insertions cost $O(n \log(d + 1))$; in-order traversal preallocates `totalCount(root)` and emits each key `count` times in $\Theta(n)$. *Ownership:* returns a fresh `int[]` preserving input.
  *Example (`[2, 2, 1, 3]`):* inserting `2` creates black root `(2, count=1)`; second `2` updates `count=2`; `1` attaches as red left child; `3` attaches as red right child, `llrbFlipColors` turns both children black and root red, and `blacken` turns root black. In-order emits `1, 2, 2, 3`.

## 🧩 Decisiones de diseño / Design decisions

| Decisión / Decision | Alternativa considerada / Alternative | Razón / Reason |
|---|---|---|
| Uso de arreglos primitivos `int[]` | `List<Integer>` o `Integer[]` | Evita *boxing/unboxing* y garantiza acceso indexado $O(1)$ contiguo para el heap plano y Hoare / Avoids boxing/unboxing and guarantees contiguous $O(1)$ indexed access for flat heap and Hoare |
| Superficie de prueba (Vía B) expuesta como métodos estáticos en `EfficientSort` con `RedBlackTree` opaco | Dejar los métodos paquete-privados o exponer campos públicos de `RedBlackNode` | Mantiene encapsulación estricta de los nodos (`private` fields) y documenta explícitamente la superficie de verificación de invariantes / Keeps strict node encapsulation (`private` fields) while explicitly exposing the invariant-verification surface |
| Preasignación exacta del arreglo de salida mediante `totalCount(root)` en `redBlackTreeSort` y `rbToSequence` | Usar un buffer dinámico redimensionable en `fillInOrder` | Garantiza emisión en $\Theta(n)$ sin realocaciones ni importar `ArrayList` / Guarantees $\Theta(n)$ emission without reallocations or importing `ArrayList` |

## 🔀 Adaptaciones idiomáticas / Idiomatic adaptations

| Especificación / Specification | Adaptación / Adaptation | Justificación / Justification |
|---|---|---|
| Layout `src/efficient_sort.ext`, `test/` y `run_tests.ext` | Layout estándar Maven (`src/main/java/efficient_sort/` y `src/test/java/efficient_sort/`), sin `run_tests` | Convención del ecosistema Java/Maven usada en las bases homologadas; `mvn test` actúa como runner / Java/Maven ecosystem convention used in homologated references; `mvn test` acts as the runner |
| Nombres `snake_case` (`quick_sort`, `merge_sort`, `heap_sort`, `red_black_tree_sort`, `sift_down`, `heap_build`, `rb_*`) | Nombres `camelCase` de Java (`quickSort`, `mergeSort`, `heapSort`, `redBlackTreeSort`, `siftDown`, `heapBuild`, `rbEmpty`, `rbInsert`, `rbToSequence`, etc.) | Convención estándar de nomenclatura de métodos en Java / Standard Java method naming convention |
| `absent` conceptual | `null` sobre `int[]`, `RedBlackTree` y `RedBlackNode` | En Java `int[]` y las referencias de objeto son anulables de forma nativa; `null` se distingue de `new int[] {}` sin `Optional` ni excepciones / In Java `int[]` and object references are natively nullable; `null` is distinct from `new int[] {}` without `Optional` or exceptions |
| `div(a, 2)` en índices no negativos | Desplazamiento de bits `>> 1` (`low + ((high - low) >> 1)`, `arr.length >> 1`, `n >> 1`) | Equivalente exacto para enteros no negativos y evita desbordamiento al calcular el punto medio / Exact equivalent for non-negative integers and prevents overflow when computing the midpoint |

## 🚨 Indicadores de fallo / Failure indicators

| Operación / Operation | Situación de fallo / Failure situation | Indicador / Indicator | Ejemplo / Example |
|---|---|---|---|
| `quickSort` / `mergeSort` / `heapSort` / `redBlackTreeSort` | Entrada ausente / Absent input | `null` | `quickSort(null)` → `null` |
| `heapBuild` | Entrada ausente / Absent input | `null` | `heapBuild(null)` → `null` |
| `siftDown` | Entrada `null` o límites inválidos (`n <= 0`, `n > arr.length`, `root < 0`, `root >= n`) / `null` input or invalid bounds | `null` (sin mutar `arr` / without mutating `arr`) | `siftDown(new int[]{4,2,1,3}, 4, -1)` → `null` |
| `rbInsert` / `rbToSequence` / `rbRoot` | Árbol ausente (`tree == null`) / Absent tree | `null` | `rbInsert(null, 5)` → `null` |
| `rbLeft` / `rbRight` | Nodo ausente (`node == null`) / Absent node | `null` | `rbLeft(null)` → `null` |
| `rbIsRed` | Nodo ausente (`node == null`, hoja conceptual negra / conceptual black leaf) | `false` | `rbIsRed(null)` → `false` |

## ✅ Cobertura de pruebas / Test coverage

**Agrupamiento / Grouping:** `unit/variant → applicable cases → logical group → file/suite → runner`
- **ES:** `quickSort`, `heapSort` (mutables *in-place*) y `mergeSort`, `redBlackTreeSort` (preservadores) → los 14 casos de `CASES` + `ABSENT_INPUT` → `mutableSortsOrderEveryCase`, `preservingSortsOrderEveryCase`, `absentInputReturnsAbsentDistinctFromPresentSequences` → `EfficientSortTest.java` → `mvn test` (JUnit 5 / Surefire).
- **ES:** `heapBuild` y `siftDown` (Vía B) → los 14 casos de `CASES` + límites inválidos y `null` → `heapBuildAndExtractionsKeepInvariants`, `heapOperationsReturnAbsentForAbsentOrInvalidInput`, `heapBuildKeepsIdentityForEmptyAndSingle`, `siftDownAcceptsFullLengthAndRejectsOtherBounds` → `EfficientSortTest.java` → `mvn test`.
- **ES:** `RedBlackTree` / LLRB (Vía B) → 6 secuencias de `TREE_INPUTS` + los 14 casos de `CASES` + `null` y árbol de 1 elemento → `treeKeepsInvariantsAfterEachInsertion`, `treeCountsDuplicatesInSingleNodes`, `treeAbsentSurfaceStaysAbsent`, `singleInsertionLeavesABlackLeafRoot` → `EfficientSortTest.java` → `mvn test`.
- **EN:** Surefire reports 11 `@Test` methods; each test iterates over the parameterized `CASES` / `TREE_INPUTS` / algorithm maps and executes assertions across all 4 algorithms and invariant checks.

| Caso de la especificación / Specification case | Cubierto / Covered | Prueba / Test | Notas / Notes |
|---|---|---|---|
| Secuencia desordenada `[12, 11, 13, 5, 6, 7]` | Sí / Yes | `CASES[0]` en `mutableSortsOrderEveryCase`, `preservingSortsOrderEveryCase`, `heapBuildAndExtractionsKeepInvariants`, `treeKeepsInvariantsAfterEachInsertion` (`EfficientSortTest.java:27,79,84,121,210`) | Verifica orden, longitud, identidad/copia e invariantes / Checks order, length, identity/copy, and invariants |
| Secuencia con duplicados `[4, 10, 3, 5, 1, 4]` | Sí / Yes | `CASES[1]` en los mismos grupos (`:29`) | Conserva multiplicidad en los 4 algoritmos / Preserves multiplicity across all 4 algorithms |
| Todos iguales `[5, 5, 5]` | Sí / Yes | `CASES[2]` (`:31`) | — |
| Ascendente `[1, 2, 3, 4, 5]` | Sí / Yes | `CASES[3]` + `heapBuildKeepsIdentityForEmptyAndSingle` (`:32,158`) | Verifica construcción bottom-up `[5, 4, 3, 1, 2]` / Verifies bottom-up build `[5, 4, 3, 1, 2]` |
| Ordenada inversamente `[9, 8, 7, 6, 5, 4]` | Sí / Yes | `CASES[4]` (`:33`) | — |
| Tamaño impar y par `[3, 1, 2]` y `[4, 2, 1, 3]` | Sí / Yes | `CASES[5..6]` (`:35-36`) | Ejercita nodos de heap con solo hijo izquierdo / Exercises heap nodes with only a left child |
| Secuencia con negativos `[0, -5, 7, -2, 3]` | Sí / Yes | `CASES[7]` (`:37`) | — |
| Dos elementos `[2, 1]`, `[1, 2]`, `[1, 1]` | Sí / Yes | `CASES[8..10]` (`:39-41`) | — |
| Negativos repetidos `[-1, 0, -1]` | Sí / Yes | `CASES[11]` (`:42`) | — |
| Un solo elemento `[1]` y vacía `[]` | Sí / Yes | `CASES[12..13]` + `heapBuildKeepsIdentityForEmptyAndSingle` + `singleInsertionLeavesABlackLeafRoot` (`:43-44,148,247`) | Verifica preservación de entrada en `mergeSort` y `redBlackTreeSort`, e identidad en `quickSort` y `heapSort` |
| Entrada ausente `absent` | Sí / Yes | `absentInputReturnsAbsentDistinctFromPresentSequences`, `heapOperationsReturnAbsentForAbsentOrInvalidInput`, `treeAbsentSurfaceStaysAbsent` (`:89,139,231`) | Prueba `null` separado de `[]`, `[0]` y `[-1]` |
| Invariantes de heap y `siftDown` | Sí / Yes | `heapBuildAndExtractionsKeepInvariants`, `siftDownAcceptsFullLengthAndRejectsOtherBounds` (`:121,164`) | Comprueba `padre >= hijos`, `prefijo <= sufijo` y sufijo ordenado tras build y cada extracción |
| Invariantes LLRB y contadores (`[1, 2]`, `[3, 2, 1]`, `[3, 1, 2]`, `[1..7]`, `[7..1]`, `[2, 2, 1, 3, 2]`) | Sí / Yes | `treeKeepsInvariantsAfterEachInsertion`, `treeCountsDuplicatesInSingleNodes` (`:210,221`) | Comprueba orden ABB, raíz negra, sin rojo-rojo, sin rojo derecho, igual altura negra y suma de `count` tras cada inserción |

## ⚠️ Limitaciones conocidas / Known limitations

| Limitación / Limitation | Impacto / Impact | Alternativa o plan / Workaround or plan |
|---|---|---|
| `Ninguna / None` | — | La implementación cumple todos los criterios de aceptación, dominio de enteros (incluidos negativos y cero), ausencia nativa `null` y cotas de complejidad sobre `int[]` / The implementation satisfies all acceptance criteria, integer domain (including negatives and zero), native `null` absence, and complexity bounds over `int[]` |

## 📝 Notas de implementación / Implementation Notes

**ES:**
- **Recursión, iteración y TCO:** Java no garantiza *Tail Call Optimization* (TCO). En `quickSortHelper`, se recurre únicamente sobre la partición más pequeña y se actualiza el límite de la mayor en un bucle `while`, acotando la profundidad de pila a $O(\log n)$ en el peor caso. En `heapSort`, `siftDownImpl` es completamente iterativo ($O(1)$ de pila). En `mergeSort` y `llrbInsert`/`fillInOrder`, la profundidad máxima de recursión es $O(\log n)$ y $O(\log(d + 1))$ respectivamente.
- **Manejo de `absent`:** El dominio de entrada es `int[]`, cuya referencia nula (`null`) representa `absent` de forma nativa y se distingue sin ambigüedad de un arreglo vacío presente (`new int[] {}`), `[0]` o `[-1]`, sin recurrir a `Optional` ni excepciones de validación.
- **Propiedad y copias:** `quickSort` y `heapSort` mutan el `int[]` recibido y devuelven la misma referencia. `mergeSort` y `redBlackTreeSort` no alteran la entrada y devuelven un nuevo `int[]` (incluidos los casos de 0 y 1 elemento mediante `arr.clone()` o asignación de tamaño exacto).
- **Superficie de prueba (Vía B):** `EfficientSort` expone `heapBuild`, `siftDown`, `rbEmpty`, `rbInsert`, `rbToSequence` y los inspectores de solo lectura `rbRoot`, `rbKey`, `rbCount`, `rbIsRed`, `rbLeft`, `rbRight` para que `EfficientSortTest` verifique todas las invariantes de heap y LLRB sin romper la encapsulación de `RedBlackNode`.
- **Almacenamiento:** No se importan colecciones de `java.util` ni módulos anteriores (`06` o `07`). `RedBlackNode` es una clase estática privada/encapsulada propia del módulo.

**EN:**
- **Recursion, iteration, and TCO:** Java does not guarantee Tail Call Optimization (TCO). In `quickSortHelper`, recursion runs only on the smaller partition while the larger partition loops via `while`, bounding stack depth to $O(\log n)$ in the worst case. In `heapSort`, `siftDownImpl` is fully iterative ($O(1)$ stack). In `mergeSort` and `llrbInsert`/`fillInOrder`, maximum recursion depth is $O(\log n)$ and $O(\log(d + 1))$, respectively.
- **Handling `absent`:** The input domain is `int[]`, whose `null` reference natively represents `absent` and is unambiguously distinct from a present empty array (`new int[] {}`), `[0]`, or `[-1]`, without `Optional` or validation exceptions.
- **Ownership and copying:** `quickSort` and `heapSort` mutate the given `int[]` in-place and return the same reference. `mergeSort` and `redBlackTreeSort` preserve the input and return a new `int[]` (including 0- and 1-element cases via `arr.clone()` or exact-size allocation).
- **Test surface (Path B):** `EfficientSort` exposes `heapBuild`, `siftDown`, `rbEmpty`, `rbInsert`, `rbToSequence`, and read-only inspectors `rbRoot`, `rbKey`, `rbCount`, `rbIsRed`, `rbLeft`, `rbRight` so `EfficientSortTest` can verify all heap and LLRB invariants without breaking `RedBlackNode` encapsulation.
- **Storage:** No `java.util` collections or previous modules (`06` or `07`) are imported. `RedBlackNode` is the module's own encapsulated static class.

**ES:** Este proyecto también está implementado en otros lenguajes. Explora el repositorio principal para consultar las demás versiones.

**EN:** This project is also implemented in other languages. Explore the main repository to see the other versions.

## 🔍 Checklist de validación / Validation checklist

- [x] **ES:** La suite nativa se ejecutó y su salida real está copiada en este README. / **EN:** The native suite ran and its real output is copied in this README.
- [x] **ES:** _Algoritmos y operaciones_ incluye explicación teórica (idea, invariantes, terminación, coste) y ejemplo razonado cuando el módulo pertenece a Core. / **EN:** _Algorithms & Operations_ includes theoretical explanation (idea, invariants, termination, cost) and a worked example for Core modules.
- [x] **ES:** No hay rutas absolutas del autor, credenciales ni salidas inventadas. / **EN:** No author absolute paths, credentials, or invented outputs.
- [x] **ES:** Los enlaces relativos resuelven dentro del repositorio y el documento es bilingüe. / **EN:** Relative links resolve inside the repository and the document is bilingual.
- [x] **ES:** Ninguna sección repite en bloque lo que ya dice la especificación. / **EN:** No section copies the specification verbatim.

## 📚 Referencias / References

| Tipo / Kind | Referencia / Reference |
|---|---|
| Especificación / Specification | [`08_Efficient_Sort`](https://yorche3.github.io/programming_languages/core/algorithms/08_Efficient_Sort/) |
| Primera base del lenguaje / First language reference | `data_structures_basics` — [`java/core/algorithms/data_structures_basics/`](../data_structures_basics/) |
| Segunda base del lenguaje / Second language reference | `numbers` — [`java/core/foundations/numbers/`](../../foundations/numbers/) |
| Documentación oficial del lenguaje / Language official docs | [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/) |

**ES:** Solo referencias consultadas de verdad. `docs/implementations/08_Efficient_Sort.md` y `docs/core/00_Project_Initialization_Guide.md` no están presentes actualmente en el monorepo.

**EN:** Only references actually consulted. `docs/implementations/08_Efficient_Sort.md` and `docs/core/00_Project_Initialization_Guide.md` are not currently present in the monorepo.
