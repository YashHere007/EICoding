package marsrover;

public class Rover {
    private final Grid grid;
    private final Position position;
    private Direction direction;

    public Rover(Grid grid, Position position, Direction direction) {
        this.grid = grid;
        this.position = position;
        this.direction = direction;
    }

    public void moveForward() {
        Position newPosition = new Position(position.getX(), position.getY());
        newPosition.move(direction);

        if (!grid.isInsideGrid(newPosition.getX(), newPosition.getY())) {
            System.out.println("Cannot move outside the grid!");
            return;
        }

        if (grid.hasObstacleAt(newPosition.getX(), newPosition.getY())) {
            System.out.println("Obstacle detected! Cannot move.");
            return;
        }

        position.move(direction);
    }

    public void turnLeft() {
        direction = direction.turnLeft();
    }

    public void turnRight() {
        direction = direction.turnRight();
    }

    public String getStatus() {
        return "Rover is at " + position + " facing " + direction;
    }
}
