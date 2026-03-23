// Define a class named PathNode that can be compared to another PathNode based on certain criteria.
class PathNode implements Comparable<PathNode> {
    // Declare private variables for the node's x and y coordinates, its value, and its heuristic score.
    private final int x;
    private final int y;
    private final int value;
    private double heuristicScore;

    // Constructor for the PathNode class. It sets the x, y coordinates, the value, and initializes the heuristic score.
    public PathNode(int x, int y, int value) {
        this.x = x; // Set the x-coordinate of the node.
        this.y = y; // Set the y-coordinate of the node.
        this.value = value; // Set the value of the node, which might represent cost, distance, etc.
        this.heuristicScore = 0.0; // Initialize the heuristic score to 0.0. This can be updated later based on specific algorithms.
    }

    // Implement the compareTo method to define how PathNode objects are compared to each other, which is required by the Comparable interface.
    @Override
    public int compareTo(PathNode other) {
        // Compare this node's value to another node's value. It's used to order nodes, for example, in a priority queue.
        return Integer.compare(this.value, other.value);
    }

    // Override the toString method to provide a meaningful string representation of a PathNode object.
    @Override
    public String toString() {
        // Return a string that shows the node's coordinates, value, and heuristic score in a readable format.
        return String.format("Node[%d, %d]: Value=%d, HeuristicScore=%.2f", x, y, value, heuristicScore);
    }
}
