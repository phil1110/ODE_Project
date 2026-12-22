package entities;

public class Sighting extends MapEntity {
    private final String species;
    private final String timestamp;
    private final String notes;

    public Sighting(String id, String species, int x, int y) {
        this(id, species, x, y, "", "");
    }

    public Sighting(String id, String species, int x, int y, String timestamp, String notes) {
        super(id, species, x, y);
        this.species = species;
        this.timestamp = timestamp;
        this.notes = notes;
    }

    public String getSpecies() {
        return species;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public String getNotes() {
        return notes;
    }

    // TODO @Override
    public String toString() {
        return species + " @ (" + x + "," + y + ")";
    }
}