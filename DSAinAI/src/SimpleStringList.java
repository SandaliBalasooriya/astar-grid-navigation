// A custom class to manage a list of strings with dynamic resizing capabilities.
class SimpleStringList {
    // An array to hold the strings in the list.
    private String[] elements;
    // Tracks the number of elements currently in the list.
    private int size = 0;

    // Constructor to initialize the list with a specific capacity.
    public SimpleStringList(int initialCapacity) {
        // Allocate initial storage for the string elements.
        elements = new String[initialCapacity];
    }

    // Method to add a new element to the list.
    public void add(String element) {
        // Check if the array is full.
        if (size == elements.length) {
            // Increase the capacity of the array to accommodate more elements.
            increaseCapacity();
        }
        // Add the new element and increment the size counter.
        elements[size++] = element;
    }

    // A private method to double the capacity of the elements array.
    private void increaseCapacity() {
        // Create a new array with double the capacity of the old one.
        String[] newElements = new String[elements.length * 2];
        // Copy existing elements into the new array.
        for (int i = 0; i < elements.length; i++) {
            newElements[i] = elements[i];
        }
        // Update the elements reference to point to the new array.
        elements = newElements;
    }

    // Method to retrieve an element at a specific index.
    public String get(int index) {
        // Check if the index is out of bounds.
        if (index < 0 || index >= size) {
            // If so, throw an exception to indicate the error.
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        // Return the element at the specified index.
        return elements[index];
    }

    // Method to get the current number of elements in the list.
    public int size() {
        // Return the size counter.
        return size;
    }
}
