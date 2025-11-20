import java.util.Scanner;

public class OrdenamientoBurbuja {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de elementos que desea agregar al arreglo: ");
        int n = scanner.nextInt();
        int[] arreglo = new int;

        System.out.println("Ingrese los números:");
        for (int i = 0; i < n; i++) {
            arreglo[i] = scanner.nextInt();
        }

        // Ordenamiento burbuja
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arreglo[j] > arreglo[j + 1]) {
                    // Intercambiar arreglo[j] y arreglo[j+1]
                    int temp = arreglo[j];
                    arreglo[j] = arreglo[j + 1];
                    arreglo[j + 1] = temp;
                }
            }
        }

        System.out.println("Arreglo ordenado en orden ascendente:");
        for (int i = 0; i < n; i++) {
            System.out.print(arreglo[i] + " ");
        }
        scanner.close();
    }
}