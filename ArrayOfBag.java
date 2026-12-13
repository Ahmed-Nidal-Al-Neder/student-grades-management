package chapter2Assignment_;

public class ArrayOfBag<T> {
    private T Items[];
    int Capacity;
    int size;

     public ArrayOfBag(int Capacity) {
        this.Capacity = Capacity;
        this.Items = (T[]) new Object[Capacity];
        size = 0;
    }

    public int Size() {
        return size;
    }

    public boolean IsFull() {
        return size == Capacity;
    }

    public boolean IsEmpty() {
        return size == 0;
    }

    public void Add(T Item) {
        if (!IsFull()) {
            Items[size] = Item;
            size++;
            System.out.println(Item + " : Item Added Successfully");
            return;
        }
        System.out.println("Bag Is Full");
    }

    public boolean contains(T item) {
        boolean isFound = false;
        if (!IsEmpty()) {
            for (int i = 0; i < size; i++) {
                if (Items[i].equals(item)) {
                    isFound = true;
                    break;
                }
            }
        }
        return isFound;
    }

    public int frequencyOf(T item) {
        int counter = 0;
        if (!IsEmpty()) {
            for (int i = 0; i < size; i++) {
                if (Items[i].equals(item)) {
                    counter++;
                }
            }
        }
        System.out.println("counter :" + counter);
        return counter;
    }

    public void Remove(T item) {
        int index = indexOf(item);
        if (!IsEmpty()) {
            if (index != -1) {
                for (int i = index; i < size - 1; i++) {
                    Items[i] = Items[i + 1];
                }
                Items[size - 1] = null;
                size--;
                System.out.println("Delete successfully ...");
            } else {
                System.out.println("Item Not Found");
            }
        } else {
            System.out.println("Bag Is Empty ...");
        }
    }

    public int indexOf(T Item) {
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (Items[i].equals(Item)) {
                index = i;
                break;
            }
        }
        return index;
    }

    public T get(int index) {
        if (index >= 0 && index < size) {
            return Items[index];
        }
        return null;
    }
}