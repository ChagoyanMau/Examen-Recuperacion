package ExamenRecuperacion;

public class App {
    
    public static int[] toArray(SingleLinkedList lista) {
        int[] arreglo = new int[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            arreglo[i] = lista.get(i);
        }
        return arreglo;
    }

    public static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            
            arr[j + 1] = key;
        }
    }

    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        SingleLinkedList calificaciones = new SingleLinkedList();
        
        calificaciones.addFirst(70);
        calificaciones.addFirst(85);
        calificaciones.addFirst(60);
        calificaciones.addFirst(90);
        
        System.out.print("Lista original: ");
        calificaciones.printList();
        
        int[] arreglo = toArray(calificaciones);
        
        insertionSort(arreglo);
        
        System.out.print("Calificaciones ordenadas: ");
        printArray(arreglo);
        
        int eliminado = calificaciones.removeAt(1);
        System.out.println("Calificación eliminada: " + eliminado);
        
        System.out.print("Lista después de eliminar: ");
        calificaciones.printList();
    }
}