package Metrolnk;

public class MinHeap {

    public static class Item {

        int vertex;
        double distance;

        public Item(int vertex, double distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

    private Item[] heap;
    private int size;

    public MinHeap(int capacity) {
        heap = new Item[Math.max(1, capacity)];
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void swap(int i, int j) {

        Item temp = heap[i];
        heap[i] = heap[j];
        heap[j] = temp;
    }

    private void up(int i) {

        while (i > 0) {

            int parent = (i - 1) / 2;

            if (heap[parent].distance <= heap[i].distance)
                break;

            swap(parent, i);
            i = parent;
        }
    }

    private void down(int i) {

        while (true) {

            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int smallest = i;

            if (left < size &&
                heap[left].distance < heap[smallest].distance)
                smallest = left;

            if (right < size &&
                heap[right].distance < heap[smallest].distance)
                smallest = right;

            if (smallest == i)
                break;

            swap(i, smallest);
            i = smallest;
        }
    }

    public void insert(int vertex, double distance) {

        if (size == heap.length) {
            Item[] bigger = new Item[heap.length * 2];
            System.arraycopy(heap, 0, bigger, 0, size);
            heap = bigger;
        }

        heap[size] = new Item(vertex, distance);
        up(size);
        size++;
    }

    public Item removeMin() {

        if (isEmpty())
            return null;

        Item result = heap[0];

        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;

        if (size > 0)
            down(0);

        return result;
    }
}
