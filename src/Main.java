public class Main {
    public static void main(String[] args) {
        
        // 1. Definimos nuestro algoritmo usando una expresión Lambda.
        // Este es el Ordenamiento de Burbuja (Bubble Sort).
        AlgoritmoOrdenacion algoritmoBurbuja = (arreglo) -> {
            int n = arreglo.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (arreglo[j] > arreglo[j + 1]) {
                        // Intercambiamos los elementos si están en el orden equivocado
                        int temporal = arreglo[j];
                        arreglo[j] = arreglo[j + 1];
                        arreglo[j + 1] = temporal;
                    }
                }
            }
        };

        // 2. Ejecutamos el analizador
        System.out.println("=== Probando Algoritmo de Burbuja ===");
        Analizador.analizarComplejidad(algoritmoBurbuja);
    }
}