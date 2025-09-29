package marsrover;

import java.util.ArrayList;
import java.util.List;

public class Grid extends GridComponent {
    private final int width;
    private final int height;
    private final List<GridComponent> obstacles = new ArrayList<>();

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void add(GridComponent component) {
        obstacles.add(component);
    }

    @Override
    public boolean hasObstacleAt(int x, int y) {
        for (GridComponent obstacle : obstacles) {
            if (obstacle.hasObstacleAt(x, y)) {
                return true;
            }
        }
        return false;
    }

    public boolean isInsideGrid(int x, int y) {
        return x >= 0 && y >= 0 && x < width && y < height;
    }
}
