public class Pruebas {
    public static void ejecutarPruebas() {

        System.out.println("===== INICIANDO PRUEBAS =====\n");

        ArbolBMas arbol = new ArbolBMas(4);

        // Datos de prueba
        int[] llaves = {10, 20, 5, 6, 15, 30, 25, 40, 45, 50};
        String[] datos = {"A","B","C","D","E","F","G","H","I","J"};

        // Insertar
        for (int i = 0; i < llaves.length; i++) {
            arbol.insertar(llaves[i], datos[i]);
        }

        System.out.println("✔ Inserción completada\n");

        // Mostrar árbol
        System.out.println("Estructura del árbol:");
        arbol.imprimirArbol();

        // 🔹 Test búsqueda
        System.out.println("\nPRUEBA DE BÚSQUEDA");

        testBuscar(arbol, 10, true);
        testBuscar(arbol, 25, true);
        testBuscar(arbol, 99, false);

        // 🔹 Test hojas enlazadas
        System.out.println("\nPRUEBA DE HOJAS ENLAZADAS");
        testHojasEnlazadas(arbol);

        // 🔹 Test recorrido por rango
        System.out.println("\nPRUEBA DE RANGO");
        arbol.recorrerRango(15, 5);

        System.out.println("\n===== FIN DE PRUEBAS =====");
    }

    public static void testBuscar(ArbolBMas arbol, int llave, boolean esperado) {

        boolean resultado = arbol.buscar(llave);

        if (resultado == esperado) {
            System.out.println("Buscar " + llave + " OK");
        } else {
            System.out.println("Buscar " + llave + " FALLÓ");
        }
    }

    public static void testHojasEnlazadas(ArbolBMas arbol) {

        NodoArbolBMas nodo = arbol.getRaiz();

        // bajar a la primera hoja
        while (!nodo.esHoja()) {
            nodo = nodo.getHijos().get(0);
        }

        boolean ordenCorrecto = true;
        int anterior = Integer.MIN_VALUE;

        while (nodo != null) {

            for (int llave : nodo.getLlaves()) {

                if (llave < anterior) {
                    ordenCorrecto = false;
                }

                anterior = llave;
                System.out.print(llave + " ");
            }

            nodo = nodo.getSiguiente();
        }

        System.out.println();

        if (ordenCorrecto) {
            System.out.println("Hojas enlazadas correctamente");
        } else {
            System.out.println("Error en enlaces de hojas");
        }
    }

}
