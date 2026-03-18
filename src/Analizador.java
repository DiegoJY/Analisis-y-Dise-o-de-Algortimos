public class Analizador {

    public static void analizarComplejidad(AlgoritmoOrdenacion algoritmo) {
        // Usamos tamaños de arreglos que se van duplicando
        int[] tamaños = {10000, 20000, 40000, 80000};
        long[] tiempos = new long[tamaños.length];

        System.out.println("Iniciando análisis de complejidad...");
        System.out.println("--------------------------------------------------");

        // 1. Fase de Medición
        for (int i = 0; i < tamaños.length; i++) {
            int n = tamaños[i];
            int[] datos = GeneradorDatos.generar(n);
            
            long inicio = System.nanoTime(); // Inicia el cronómetro
            algoritmo.ordenar(datos);        // Ejecuta TU algoritmo
            long fin = System.nanoTime();    // Detiene el cronómetro
            
            tiempos[i] = fin - inicio;
            
            // Convertimos nanosegundos a milisegundos para leerlo mejor
            double ms = tiempos[i] / 1_000_000.0;
            System.out.println("N = " + n + " | Tiempo de ejecución: " + String.format("%.2f", ms) + " ms");
        }

        // 2. Fase de Deducción Matemática
        // Comparamos el tiempo del arreglo más grande (80k) con el anterior (40k)
        double razonCrecimiento = (double) tiempos[3] / tiempos[2];
        
        System.out.println("--------------------------------------------------");
        System.out.println("Razón de crecimiento al duplicar N: " + String.format("%.2f", razonCrecimiento));
        System.out.print("Conclusión: Tu algoritmo tiene una complejidad estimada de ");
        
        // Evaluamos la razón de crecimiento
        if (razonCrecimiento < 1.5) {
            System.out.println("O(1) u O(log n) - [Constante o Logarítmica]");
        } else if (razonCrecimiento >= 1.5 && razonCrecimiento < 2.5) {
            System.out.println("O(n) - [Lineal]");
        } else if (razonCrecimiento >= 2.5 && razonCrecimiento < 3.5) {
            System.out.println("O(n log n) - [Linealítmica - Excelente para ordenar]");
        } else {
            System.out.println("O(n^2) - [Cuadrática - Típica de Burbuja o Inserción]");
        }
    }
}