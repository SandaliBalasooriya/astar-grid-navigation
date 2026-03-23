import java.util.*; // Importing utility classes for data structures like lists and maps
import java.io.*; // Importing input/output classes for file handling

public class PathfindingSimulation {
    private final int[][] grid; // Matrix to represent the grid
    private final Node startNode, goalNode; // Nodes for start and goal positions
    private static final int EMPTY = 0, OBSTACLE = 1, PATH = 2, START = 3, GOAL = 4; // Constants to represent cell states
    private final int rows, columns; // Dimensions of the grid

    // Constructor to initialize the simulation with a file path
    public PathfindingSimulation(String filePath) throws FileNotFoundException {
        File file = new File(filePath); // Creating a file instance from the provided file path
        Scanner scanner = new Scanner(file); // Scanner to read the file

        System.out.println("Reading grid size..."); // Informing the user
        rows = scanner.nextInt(); // Reading number of rows
        columns = scanner.nextInt(); // Reading number of columns
        grid = new int[rows][columns]; // Initializing the grid matrix

        System.out.println("Reading start position..."); // Informing the user
        int startX = scanner.nextInt(); // Reading start X coordinate
        int startY = scanner.nextInt(); // Reading start Y coordinate
        System.out.println("Reading goal position..."); // Informing the user
        int goalX = scanner.nextInt(); // Reading goal X coordinate
        int goalY = scanner.nextInt(); // Reading goal Y coordinate
        startNode = new Node(startX, startY, 0, heuristic(startX, startY, goalX, goalY)); // Creating start node
        goalNode = new Node(goalX, goalY, 0, 0); // Creating goal node

        for (int[] row : grid) Arrays.fill(row, EMPTY); // Setting all cells to EMPTY
        grid[startX][startY] = START; // Marking the start position
        grid[goalX][goalY] = GOAL; // Marking the goal position

        System.out.println("Reading number of obstacles..."); // Informing the user
        int numberOfObstacles = scanner.nextInt(); // Reading the number of obstacles
        for (int i = 0; i < numberOfObstacles; i++) {
            System.out.println("Reading obstacle " + (i + 1)); // Informing the user
            int obstacleX = scanner.nextInt(); // Reading obstacle X coordinate
            int obstacleY = scanner.nextInt(); // Reading obstacle Y coordinate
            grid[obstacleX][obstacleY] = OBSTACLE; // Marking the obstacle
        }
        scanner.close(); // Closing the scanner
    }

    // Method to find a path from start to goal
    public List<Node> findPath() {
        PriorityQueue<Node> openSet = new PriorityQueue<>(Comparator.comparingInt(n -> n.fCost)); // Priority queue for open set
        Map<Node, Node> cameFrom = new HashMap<>(); // Map to track the best path
        Map<Node, Integer> gScore = new HashMap<>(Map.of(startNode, 0)); // Map to track scores for each node
        openSet.add(startNode); // Adding start node to open set

        while (!openSet.isEmpty()) { // Looping until open set is empty
            Node current = openSet.poll(); // Getting node with lowest fCost

            if (current.equals(goalNode)) { // Check if current node is goal
                return reconstructPath(cameFrom, current); // Construct and return path
            }

            for (Node neighbor : getNeighbors(current)) { // Looping through neighbors
                int tentativeGScore = gScore.getOrDefault(current, Integer.MAX_VALUE) + distance(current, neighbor); // Calculating tentative gScore
                if (tentativeGScore < gScore.getOrDefault(neighbor, Integer.MAX_VALUE)) { // If tentative gScore is better
                    cameFrom.put(neighbor, current); // Updating best path
                    gScore.put(neighbor, tentativeGScore); // Updating score
                    neighbor.gCost = tentativeGScore; // Updating neighbor's gCost
                    neighbor.fCost = tentativeGScore + heuristic(neighbor.x, neighbor.y, goalNode.x, goalNode.y); // Updating neighbor's fCost
                    if (!openSet.contains(neighbor)) { // If neighbor not in open set
                        openSet.add(neighbor); // Add neighbor to open set
                    }
                }
            }
        }

        return null; // Return null if no path found
    }

    // Method to get neighbors of a node
    private List<Node> getNeighbors(Node node) {
        List<Node> neighbors = new ArrayList<>(); // List to hold neighbors

        // Directions for neighbors (up, down, left, right, and diagonals)
        int[][] directions = {
                {0, 1}, {1, 0}, {0, -1}, {-1, 0},
                {-1, -1}, {-1, 1}, {1, -1}, {1, 1}
        };

        for (int[] dir : directions) { // Looping through directions
            int nx = node.x + dir[0]; // Calculating neighbor X coordinate
            int ny = node.y + dir[1]; // Calculating neighbor Y coordinate
            if (nx >= 0 && nx < rows && ny >= 0 && ny < columns && grid[nx][ny] != OBSTACLE) { // If neighbor is within grid and not an obstacle
                neighbors.add(new Node(nx, ny, node.gCost + distance(node, new Node(nx, ny, 0, 0)), heuristic(nx, ny, goalNode.x, goalNode.y))); // Add neighbor to list
            }
        }
        return neighbors; // Return list of neighbors
    }

    // Method to calculate distance between two nodes
    private int distance(Node a, Node b) {
        return Math.abs(a.x - b.x) == 1 && Math.abs(a.y - b.y) == 1 ? 14 : 10; // 14 for diagonals, 10 for straight
    }

    // Heuristic function to estimate distance from a node to goal
    private int heuristic(int x1, int y1, int x2, int y2) {
        return (Math.abs(x1 - x2) + Math.abs(y1 - y2)) * 10; // Using Manhattan distance, multiplied by 10
    }

    // Method to reconstruct path from start to goal
    private List<Node> reconstructPath(Map<Node, Node> cameFrom, Node current) {
        LinkedList<Node> path = new LinkedList<>(); // Creating path as linked list
        while (current != null) { // Looping until reaching start node
            path.addFirst(current); // Adding current node to the start of the list
            current = cameFrom.get(current); // Moving to predecessor
        }
        return path; // Returning the path
    }

    // Method to execute simulation and print results
    public void executeSimulation() {
        List<Node> path = findPath(); // Finding path
        if (path != null) { // If path is found
            for (Node node : path) { // Looping through path
                if (!node.equals(startNode) && !node.equals(goalNode)) { // If node is not start or goal
                    grid[node.x][node.y] = PATH; // Marking node as part of path
                }
            }
            System.out.println("Path found from Start to Goal."); // Informing user
        } else {
            System.out.println("No path found."); // Informing user if no path found
        }
        printGrid(); // Printing grid
    }

    // Method to print the grid with path, start, goal, and obstacles
    private void printGrid() {
        System.out.println("| Grid (S: Start, G: Goal, X: Obstacle, *: Path) |");

        System.out.print("+");
        for (int j = 0; j < columns; j++) {
            System.out.print("---+");
        }
        System.out.println();

        for (int i = 0; i < rows; i++) {
            System.out.print("|");
            for (int j = 0; j < columns; j++) {
                char symbol; // Variable to hold symbol for cell
                switch (grid[i][j]) { // Determining cell state
                    case EMPTY:
                        symbol = ' '; // Empty cell
                        break;
                    case OBSTACLE:
                        symbol = 'X'; // Obstacle
                        break;
                    case PATH:
                        symbol = '*'; // Path
                        break;
                    case START:
                        symbol = 'S'; // Start
                        break;
                    case GOAL:
                        symbol = 'G'; // Goal
                        break;
                    default:
                        symbol = '?'; // Unknown (should not happen)
                        break;
                }
                System.out.printf(" %c |", symbol); // Printing cell symbol
            }
            System.out.println();

            System.out.print("+");
            for (int j = 0; j < columns; j++) {
                System.out.print("---+");
            }
            System.out.println();
        }

        System.out.println("Path visualization within the grid."); // Informing user
    }

    // Inner class to represent a node in the grid
    static class Node {
        final int x, y; // Coordinates of the node
        int gCost, fCost; // Cost from start to this node, and heuristic cost to goal

        // Constructor for node
        Node(int x, int y, int gCost, int hCost) {
            this.x = x;
            this.y = y;
            this.gCost = gCost; // Actual cost
            this.fCost = gCost + hCost; // Total cost
        }

        // Equals method to compare nodes
        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Node node = (Node) o;
            return x == node.x && y == node.y; // Nodes are equal if their coordinates match
        }

        // HashCode method for node
        @Override
        public int hashCode() {
            return Objects.hash(x, y); // Generating hash based on coordinates
        }
    }
}
