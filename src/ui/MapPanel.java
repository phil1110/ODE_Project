package ui;

import entities.Sighting;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;

public class MapPanel extends Region {
    private final Canvas canvas;
    private final List<Sighting> sightings = new ArrayList<>();

    public MapPanel(double width, double height) {
        this.canvas = new Canvas(width, height);
        setPrefSize(width, height);
        setMinSize(width, height);
        setMaxSize(width, height);
        getChildren().add(canvas);
        redraw();
    }

    public void setSightings(List<Sighting> updated) {
        sightings.clear();
        if (updated != null) {
            sightings.addAll(updated);
        }
        redraw();
    }

    public void addSighting(Sighting sighting) {
        if (sighting != null) {
            sightings.add(sighting);
            redraw();
        }
    }

    public void clear() {
        sightings.clear();
        redraw();
    }

    public List<Sighting> getSightings() {
        return Collections.unmodifiableList(sightings);
    }

    public void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        double w = canvas.getWidth();
        double h = canvas.getHeight();

        gc.setFill(Color.rgb(230, 240, 235));
        gc.fillRect(0, 0, w, h);

        // Subtle grid so coordinates are easy to sanity-check during smoke tests
        gc.setStroke(Color.rgb(200, 215, 208));
        gc.setLineWidth(1);
        for (int x = 0; x <= w; x += 50) {
            gc.strokeLine(x, 0, x, h);
        }
        for (int y = 0; y <= h; y += 50) {
            gc.strokeLine(0, y, w, y);
        }

        gc.setStroke(Color.rgb(120, 140, 130));
        gc.strokeRect(0.5, 0.5, w - 1, h - 1);

        for (Sighting s : sightings) {
            double x = clamp(s.getX(), 8, w - 8);
            double y = clamp(s.getY(), 8, h - 8);

            gc.setFill(Color.CRIMSON);
            gc.fillOval(x - 5, y - 5, 10, 10);

            gc.setStroke(Color.WHITE);
            gc.setLineWidth(1.5);
            gc.strokeOval(x - 5, y - 5, 10, 10);

            gc.setFill(Color.rgb(25, 25, 25));
            gc.fillText(s.getSpecies() + " (" + s.getX() + "," + s.getY() + ")", x + 8, y + 4);
        }
    }

    private double clamp(double value, double min, double max) {
        return Math.max(min, Math.min(max, value));
    }
}