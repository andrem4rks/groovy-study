package org.example.item_02_array_initialization

class ArrayInitializationTest {
    static void main(String[] args) {

        // Não compila
        // int[] array = {1, 2, 3};

        // compila dessa forma
        int[] array = [1, 2, 3]

        // dessa
        def array2 = [1, 2, 3]

        // e no Groovy 3+, também compila nessas
        def array3 = new int[]{1, 2, 3}
    }
}
