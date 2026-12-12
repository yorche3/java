package efficient_sort;

/**
 * Ordenamientos por comparación del módulo 08.
 *
 * <p>Contrato: una entrada ausente devuelve {@code null}; una entrada vacía devuelve una
 * secuencia vacía presente. Sin excepciones de validación.
 *
 * <p>Propiedad de la salida:
 *
 * <ul>
 *   <li>{@code quickSort} y {@code heapSort} ordenan <em>in-place</em> y devuelven la misma
 *       secuencia recibida, incluso para cero o un elemento.
 *   <li>{@code mergeSort} y {@code redBlackTreeSort} devuelven una secuencia nueva sin modificar
 *       la entrada, incluso para cero o un elemento.
 * </ul>
 *
 * <p>Costes: quick es Hoare con pivote central, {@code O(n log n)} en promedio y {@code O(n^2)} en
 * el peor caso, con pila {@code O(log n)} porque solo recurre la partición menor; merge es {@code
 * O(n log n)} en todos los casos, estable y con buffer auxiliar {@code O(n)}; heap es {@code O(n
 * log n)} con {@code O(1)} auxiliar sobre el array mutable; el árbol rojo-negro LLRB 2-3 construye
 * en {@code O(n log(d + 1))} y emite en {@code Theta(n)} repitiendo el contador de cada clave.
 *
 * <p>Los enteros del array son el dominio. Las cotas suponen comparaciones y escrituras de coste
 * constante, garantizadas por el acceso indexado {@code O(1)} de {@code int[]}.
 *
 * <p>Superficie de prueba (no es API de dominio adicional): {@code heapBuild} y {@code siftDown}
 * para verificar el heap, y {@code rbEmpty}, {@code rbInsert}, {@code rbToSequence} más los
 * inspectores de solo lectura para verificar las invariantes del árbol. Una llamada pública
 * inválida devuelve ausencia ({@code null}) sin mutar la estructura.
 */
public final class EfficientSort {

    private EfficientSort() {
    }

    // ===== Quick Sort: Hoare con pivote central =====

    /**
     * Partición de Hoare. Devuelve una frontera {@code j} con {@code low <= j < high}, no la
     * posición final del pivote.
     */
    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[low + ((high - low) >> 1)];
        int i = low;
        int j = high;
        while (true) {
            while (i < high && arr[i] < pivot) {
                i++;
            }
            while (j > low && arr[j] > pivot) {
                j--;
            }
            if (i >= j) {
                return j;
            }
            swap(arr, i, j);
            i++;
            j--;
        }
    }

    /** Recurre solo la partición menor e itera la mayor: pila {@code O(log n)}. */
    private static void quickSortHelper(int[] arr, int low, int high) {
        while (low < high) {
            int p = partition(arr, low, high);
            if (p - low < high - p - 1) {
                quickSortHelper(arr, low, p);
                low = p + 1;
            } else {
                quickSortHelper(arr, p + 1, high);
                high = p;
            }
        }
    }

    /** Hoare con pivote central. Ordena in-place y devuelve la misma secuencia. */
    public static int[] quickSort(int[] arr) {
        if (arr == null) {
            return null;
        }
        if (arr.length <= 1) {
            return arr;
        }
        quickSortHelper(arr, 0, arr.length - 1);
        return arr;
    }

    private static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // ===== Merge Sort: división a la mitad y fusión estable =====

    private static int[] merge(int[] left, int[] right) {
        int[] result = new int[left.length + right.length];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < left.length && j < right.length) {
            // La izquierda gana en igualdad: fusión estable.
            if (left[i] <= right[j]) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }
        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
        return result;
    }

    /** Reconstruye la secuencia por niveles; la copia base cubre los tamaños cero y uno. */
    private static int[] mergeSortCopy(int[] arr) {
        if (arr.length <= 1) {
            return arr.clone();
        }
        int mid = arr.length >> 1;
        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];
        System.arraycopy(arr, 0, left, 0, mid);
        System.arraycopy(arr, mid, right, 0, arr.length - mid);
        return merge(mergeSortCopy(left), mergeSortCopy(right));
    }

    /** Devuelve una secuencia nueva y preserva la entrada, incluso para cero o un elemento. */
    public static int[] mergeSort(int[] arr) {
        if (arr == null) {
            return null;
        }
        return mergeSortCopy(arr);
    }

    // ===== Heap Sort: max-heap plano con sift_down iterativo =====

    /** Sift-down iterativo; requiere {@code 0 <= root < n <= arr.length}. */
    private static void siftDownImpl(int[] arr, int n, int root) {
        int half = n >> 1;
        while (root < half) {
            int largest = root;
            int left = 2 * root + 1;
            if (arr[left] > arr[largest]) {
                largest = left;
            }
            if (left + 1 < n && arr[left + 1] > arr[largest]) {
                largest = left + 1;
            }
            if (largest == root) {
                return;
            }
            swap(arr, root, largest);
            root = largest;
        }
    }

    /** Max-heap plano. Ordena in-place y devuelve la misma secuencia. */
    public static int[] heapSort(int[] arr) {
        if (arr == null) {
            return null;
        }
        if (arr.length <= 1) {
            return arr;
        }
        heapBuild(arr);
        for (int end = arr.length - 1; end > 0; end--) {
            swap(arr, 0, end);
            siftDownImpl(arr, end, 0);
        }
        return arr;
    }

    /**
     * Construcción bottom-up en {@code O(n)} sobre la secuencia recibida; devuelve la misma
     * secuencia para que la prueba pueda seguir verificando el heap tras cada extracción.
     */
    public static int[] heapBuild(int[] arr) {
        if (arr == null) {
            return null;
        }
        int n = arr.length;
        for (int i = (n >> 1) - 1; i >= 0; i--) {
            siftDownImpl(arr, n, i);
        }
        return arr;
    }

    /**
     * Repara el subárbol con raíz {@code root} dentro del heap activo {@code [0, n)}.
     *
     * <p>Requiere {@code 0 <= root < n <= arr.length}. Una llamada inválida devuelve ausencia sin
     * mutar la secuencia.
     */
    public static int[] siftDown(int[] arr, int n, int root) {
        if (arr == null || n <= 0 || n > arr.length || root < 0 || root >= n) {
            return null;
        }
        siftDownImpl(arr, n, root);
        return arr;
    }

    // ===== Red-Black Tree Sort: LLRB 2-3 con contador =====

    /** Árbol del módulo; opaco fuera de esta clase. */
    public static final class RedBlackTree {
        private RedBlackNode root;

        private RedBlackTree() {
            this.root = null;
        }
    }

    /** Nodo propio del módulo. {@code count} es la multiplicidad de la clave. */
    public static final class RedBlackNode {
        private int key;
        private int count;
        private boolean red;
        private RedBlackNode left;
        private RedBlackNode right;

        private RedBlackNode(int value) {
            this.key = value;
            this.count = 1;
            this.red = true;
            this.left = null;
            this.right = null;
        }
    }

    /** {@code null} es la hoja conceptual negra: {@code isRed} es falso y no se leen campos. */
    private static boolean isRed(RedBlackNode node) {
        return node != null && node.red;
    }

    private static RedBlackNode llrbRotateLeft(RedBlackNode node) {
        RedBlackNode child = node.right;
        node.right = child.left;
        child.left = node;
        child.red = node.red;
        node.red = true;
        return child;
    }

    private static RedBlackNode llrbRotateRight(RedBlackNode node) {
        RedBlackNode child = node.left;
        node.left = child.right;
        child.right = node;
        child.red = node.red;
        node.red = true;
        return child;
    }

    private static void llrbFlipColors(RedBlackNode node) {
        node.red = !node.red;
        node.left.red = !node.left.red;
        node.right.red = !node.right.red;
    }

    private static RedBlackNode llrbInsert(RedBlackNode node, int value) {
        if (node == null) {
            return new RedBlackNode(value);
        }
        if (value < node.key) {
            node.left = llrbInsert(node.left, value);
        } else if (value > node.key) {
            node.right = llrbInsert(node.right, value);
        } else {
            node.count++;
        }
        if (isRed(node.right) && !isRed(node.left)) {
            node = llrbRotateLeft(node);
        }
        if (isRed(node.left) && isRed(node.left.left)) {
            node = llrbRotateRight(node);
        }
        if (isRed(node.left) && isRed(node.right)) {
            llrbFlipColors(node);
        }
        return node;
    }

    private static RedBlackNode blacken(RedBlackNode node) {
        if (node != null) {
            node.red = false;
        }
        return node;
    }

    /** Suma los contadores del subárbol para preasignar la salida. */
    private static int totalCount(RedBlackNode node) {
        if (node == null) {
            return 0;
        }
        return node.count + totalCount(node.left) + totalCount(node.right);
    }

    /** Emisión in-order con salida preasignada: {@code Theta(n)}. */
    private static void fillInOrder(RedBlackNode node, int[] out, int[] position) {
        if (node == null) {
            return;
        }
        fillInOrder(node.left, out, position);
        for (int i = 0; i < node.count; i++) {
            out[position[0]++] = node.key;
        }
        fillInOrder(node.right, out, position);
    }

    /** Inserta en un LLRB con contador, recorre in-order y devuelve una secuencia nueva. */
    public static int[] redBlackTreeSort(int[] arr) {
        if (arr == null) {
            return null;
        }
        RedBlackNode root = null;
        for (int value : arr) {
            root = blacken(llrbInsert(root, value));
        }
        int[] result = new int[totalCount(root)];
        fillInOrder(root, result, new int[] {0});
        return result;
    }

    // ===== Superficie de prueba del árbol =====

    public static RedBlackTree rbEmpty() {
        return new RedBlackTree();
    }

    /** Inserción completa: repara el camino recorrido y pinta la raíz de negro. */
    public static RedBlackTree rbInsert(RedBlackTree tree, int value) {
        if (tree == null) {
            return null;
        }
        tree.root = blacken(llrbInsert(tree.root, value));
        return tree;
    }

    /** Emisión in-order; ausencia entra, ausencia sale. */
    public static int[] rbToSequence(RedBlackTree tree) {
        if (tree == null) {
            return null;
        }
        int[] result = new int[totalCount(tree.root)];
        fillInOrder(tree.root, result, new int[] {0});
        return result;
    }

    public static RedBlackNode rbRoot(RedBlackTree tree) {
        return tree == null ? null : tree.root;
    }

    /** Los inspectores de nodo requieren un nodo presente; {@code null} es el hijo ausente. */
    public static int rbKey(RedBlackNode node) {
        return node.key;
    }

    public static int rbCount(RedBlackNode node) {
        return node.count;
    }

    public static boolean rbIsRed(RedBlackNode node) {
        return node != null && node.red;
    }

    public static RedBlackNode rbLeft(RedBlackNode node) {
        return node == null ? null : node.left;
    }

    public static RedBlackNode rbRight(RedBlackNode node) {
        return node == null ? null : node.right;
    }
}
