package marsrover;

public abstract class GridComponent {
    public void add(GridComponent component) {
        throw new UnsupportedOperationException();
    }

    public boolean hasObstacleAt(int x, int y) {
        return false;
    }
}
