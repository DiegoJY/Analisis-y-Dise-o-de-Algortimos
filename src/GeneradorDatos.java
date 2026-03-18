import java.util.Random;

public class GeneradorDatos {
    
    // Método estático para no tener que instanciar la clase cada vez
    public static int[] generar(int tamaño) {
        int[] arreglo = new int[tamaño];
        Random rand = new Random();
        
        for (int i = 0; i < tamaño; i++) {
            // Llenamos el arreglo con números aleatorios del 0 al 9999
            arreglo[i] = rand.nextInt(10000); 
        }
        
        return arreglo;
    }
}