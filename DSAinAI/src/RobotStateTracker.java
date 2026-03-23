// Defines a class to track the state of a robot
public class RobotStateTracker {

    // Defines possible directions the robot can face
    enum Direction {
        NORTH, EAST, SOUTH, WEST
    }

    // Variables to hold the robot's current position on a grid
    private int positionX; // X-coordinate
    private int positionY; // Y-coordinate
    private Direction currentDirection; // The direction the robot is facing

    // Constructor: Initializes the robot's position and direction when a new RobotStateTracker object is created
    public RobotStateTracker(int startX, int startY, Direction startDirection) {
        this.positionX = startX; // Sets initial X-coordinate
        this.positionY = startY; // Sets initial Y-coordinate
        this.currentDirection = startDirection; // Sets initial direction facing
    }

    // Getter method for the robot's X-coordinate
    public int getPositionX() {
        return positionX;
    }

    // Setter method to update the robot's X-coordinate
    public void setPositionX(int x) {
        this.positionX = x;
    }

    // Getter method for the robot's Y-coordinate
    public int getPositionY() {
        return positionY;
    }

    // Setter method to update the robot's Y-coordinate
    public void setPositionY(int y) {
        this.positionY = y;
    }

    // Getter method for the robot's current direction
    public Direction getCurrentDirection() {
        return currentDirection;
    }

    // Setter method to update the robot's direction
    public void setCurrentDirection(Direction direction) {
        this.currentDirection = direction;
    }

    // Overrides the default toString method to provide a meaningful string representation of the robot's state
    @Override
    public String toString() {
        // Returns a string describing the robot's position and direction
        return String.format("Robot's Position: (%d, %d) facing %s", positionX, positionY, currentDirection);
    }
}
