package ExamenRecuperacion;

public class SingleLinkedList {
    private int size;
    private Node head;

    public SingleLinkedList() {
        this.size = 0;
        this.head = null;
    }

    public void addFirst(int data) {
        Node nuevo = new Node(data);
        nuevo.next = head;
        head = nuevo;
        size++;
    }

    public int removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Índice inválido: " + index);
        }
        
        int valorEliminado;
        
        if (index == 0) {
            valorEliminado = head.data;
            head = head.next;
        } else {
            Node temporal = head;
            for (int i = 0; i < index - 1; i++) {
                temporal = temporal.next;
            }
            valorEliminado = temporal.next.data;
            temporal.next = temporal.next.next;
        }
        
        size--;
        return valorEliminado;
    }

    public void printList() {
        Node temporal = head;
        while (temporal != null) {
            System.out.print(temporal.data);
            if (temporal.next != null) {
                System.out.print(", ");
            }
            temporal = temporal.next;
        }
        System.out.println();
    }

    public int size() {
        return size;
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Indice invalido: " + index);
        }
        Node temporal = head;
        for (int i = 0; i < index; i++) {
            temporal = temporal.next;
        }
        return temporal.data;
    }
}