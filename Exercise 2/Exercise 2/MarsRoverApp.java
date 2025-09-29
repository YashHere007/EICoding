package marsrover;

public class MarsRoverApp {
    public static void main(String[] args) {
        // Create grid
        Grid grid = new Grid(10, 10);
        grid.add(new Obstacle(2, 2));
        grid.add(new Obstacle(3, 5));

        // Initialize rover
        Position start = new Position(0, 0);
        Rover rover = new Rover(grid, start, Direction.NORTH);

        // Controller
        RoverController controller = new RoverController(rover);

        System.out.println("Initial Status: " + rover.getStatus());

        // Commands: M -> Move, L -> Turn Left, R -> Turn Right
        controller.executeCommands("MMRMLM");

        System.out.println("Final Status: " + rover.getStatus());
    }
}
