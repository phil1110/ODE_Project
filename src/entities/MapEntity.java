package entities;

// TODO
public abstract class MapEntity {
    protected final String id;
    protected String label;
    protected int x;
    protected int y;

    protected MapEntity(String id, String label, int x, int y) {
        this.id = id;
        this.label = label;
        this.x = x;
        this.y = y;
    }

    public String getId() {
        return id;
    }

    public String getLabel() {
        return label;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    // TODO toString
}