import java.util.ArrayList;

public class TaskHeap {
    
    private ArrayList<Task> heap;

    public TaskHeap() {
        heap = new ArrayList<Task>();
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }

    public void insert(Task task) {
        heap.add(task);
        heapifyUp(heap.size() - 1);
    }

    public Task peek() {
        
        if (isEmpty()) {
            return null;
        }
        return heap.get(0);
    }

    public Task remove() {
        
        if (isEmpty()) {
            return null;
        }

        Task root = heap.get(0);
        Task last = heap.remove(heap.size() - 1);

        if (!heap.isEmpty()) {
            heap.set(0, last);
            heapifyDown(0);
        }

        return root;
    }

    private void heapifyUp(int index) {
        
        while (index > 0) {
            
            int parentIndex = (index - 1) / 2;

            if (heap.get(index).getPriority() > heap.get(parentIndex).getPriority()) {
                swap(index, parentIndex);
                index = parentIndex;
            } else {
                break;
            }
        }
    }

    private void heapifyDown(int index) {
        int size = heap.size();

        while (true) {
            
            
            int leftChild = 2 * index + 1;
            int rightChild = 2 * index + 2;
            int largest = index;

            if (leftChild < size &&
                heap.get(leftChild).getPriority() > heap.get(largest).getPriority()) {
                largest = leftChild;
            }

            if (rightChild < size &&
                heap.get(rightChild).getPriority() > heap.get(largest).getPriority()) {
                largest = rightChild;
            }

            if (largest != index) {
                swap(index, largest);
                index = largest;
            } else {
                break;
            }
        }
    }

    private void swap(int i, int j) {
        
        Task temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public void showAllTasks() {
        
        if (isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        System.out.println("Tasks in heap:");
        for (Task task : heap) {
            System.out.println(task);
        }
    }
}