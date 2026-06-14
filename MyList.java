public class MyList {
    private int[] data;
    private int size;

    public MyList() {
        data = new int[10];
        size = 0;
    }


    public void add(int value) {
        ensureCapacity();
        data[size++] = value;
    }


    public void add(int index, int value) {
        checkIndexForAdd(index);
        ensureCapacity();

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        data[index] = value;
        size++;
    }


    public void remove(int index) {
        checkIndex(index);

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        size--;
    }


    public int get(int index) {
        checkIndex(index);
        return data[index];
    }


    public int size() {
        return size;
    }


    public int capacity() {
        return data.length;
    }

    private void ensureCapacity() {
        if (size >= data.length) {
            int newCapacity = data.length * 2;
            int[] newData = new int[newCapacity];

            for (int i = 0; i < data.length; i++) {
                newData[i] = data[i];
            }

            data = newData;
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
    }

    private void checkIndexForAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Invalid index for insert: " + index);
        }
    }
}