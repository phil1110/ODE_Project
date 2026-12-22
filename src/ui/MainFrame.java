package ui;

import client.PokedexClient;
import entities.Sighting;
import java.util.ArrayList;
import java.util.List;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainFrame extends Application {
    private final PokedexClient client = new PokedexClient("localhost", 4711);
    private final ObservableList<String> sightingItems = FXCollections.observableArrayList();
    private final List<Sighting> sightings = new ArrayList<>();

    @FXML private TextArea logArea = new TextArea();
    @FXML private ListView<String> sightingListView = new ListView<>();
    private final MapPanel mapPanel = new MapPanel(420, 360);

    @FXML private TextField idField = new TextField();
    @FXML private TextField speciesField = new TextField();
    @FXML private TextField xField = new TextField();
    @FXML private TextField yField = new TextField();

    @FXML private Button addBtn = new Button("Add Sighting");
    @FXML private Button clearBtn = new Button("Clear View");

    @Override
    public void start(Stage primaryStage) throws Exception {
        boolean isFxml = false; // flip to true only when FXML controller/fx:id wiring is ready
        Scene scene;

        if (isFxml) {
            FXMLLoader loader = new FXMLLoader(MainFrame.class.getResource("MainFrameGUI.fxml"));
            loader.setController(this);
            scene = new Scene(loader.load());
        } else {
            Pane pane = new Pane();
            setupUI(pane);
            scene = new Scene(pane);
        }

        setupEvents();
        mapPanel.redraw();

        primaryStage.setScene(scene);
        primaryStage.setTitle("Javamon");
        primaryStage.show();
    }

    public void setupUI(Pane pane) {
        VBox root = new VBox();
        root.setPrefSize(840, 600);

        logArea.setPrefSize(840, 170);
        logArea.setEditable(false);

        VBox form = new VBox(10);
        form.setPrefWidth(200);
        form.setPadding(new Insets(10));

        idField.setPromptText("ID");
        speciesField.setPromptText("Species");
        xField.setPromptText("X");
        yField.setPromptText("Y");

        form.getChildren().addAll(idField, speciesField, xField, yField, addBtn, clearBtn);

        sightingListView.setPrefWidth(220);
        sightingListView.setItems(sightingItems);

        HBox mapBox = new HBox(mapPanel);
        mapBox.setPadding(new Insets(10));

        BorderPane body = new BorderPane();
        body.setLeft(form);
        body.setCenter(mapBox);
        body.setRight(sightingListView);

        root.getChildren().addAll(logArea, body);
        pane.getChildren().add(root);
    }

    private void setupEvents() {
        addBtn.setOnAction(e -> addSighting());
        clearBtn.setOnAction(e -> clearSightings());
        log("Ready.");
    }

    @FXML
    private void addSighting() {
        try {
            String id = idField.getText().trim();
            String species = speciesField.getText().trim();
            int x = Integer.parseInt(xField.getText().trim());
            int y = Integer.parseInt(yField.getText().trim());

            Sighting sighting = new Sighting(id, species, x, y);
            String response = client.addSighting(sighting);

            if ("OK".equals(response)) {
                sightings.add(sighting);
                sightingItems.add(id + " | " + species + " (" + x + ", " + y + ")");
                mapPanel.addSighting(sighting);
                log("Added sighting: " + species + " at (" + x + ", " + y + ").");
            } else {
                log("Server rejected or unreachable: " + response);
            }
        } catch (NumberFormatException ex) {
            log("Invalid input: X and Y must be integers.");
        }
    }

    @FXML
    private void clearSightings() {
        sightings.clear();
        sightingItems.clear();
        mapPanel.clear();
        log("Cleared local view.");
    }

    private void log(String message) {
        logArea.appendText(message + "\n");
    }

    public static void main(String[] args) {
        launch(args);
    }
}