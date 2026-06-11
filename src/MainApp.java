import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainApp extends Application {

    BugService service = new BugService();
    TableView<Bug> table = new TableView<>();
    ObservableList<Bug> bugList = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {

        // ---------- LEFT PANEL (FORM) ----------
        TextField titleField = new TextField();
        titleField.setPromptText("Bug Title");

        TextField severityField = new TextField();
        severityField.setPromptText("Severity (1-4)");

        TextField priorityField = new TextField();
        priorityField.setPromptText("Priority (1-10)");

        Button reportBtn = new Button("Report Bug");
        reportBtn.setOnAction(e -> {
            Bug bug = service.reportBug(
                    titleField.getText(),
                    Integer.parseInt(severityField.getText()),
                    Integer.parseInt(priorityField.getText())
            );

            bugList.add(bug);
            table.setItems(bugList);
        });

        Button assignBtn = new Button("Assign Bug");
        assignBtn.setOnAction(e -> {
            Bug bug = service.assignBug("Dev-A");
            table.refresh();
        });

        Button fixBtn = new Button("Fix Bug");
        fixBtn.setOnAction(e -> {
            Bug bug = service.fixBug();
            table.refresh();
        });

        Button closeBtn = new Button("Close Bug");
        closeBtn.setOnAction(e -> {
            Bug bug = service.closeBug();
            table.refresh();
        });

        VBox leftPanel = new VBox(10,
                new Label("Report New Bug"),
                titleField,
                severityField,
                priorityField,
                reportBtn,
                assignBtn,
                fixBtn,
                closeBtn
        );

        // ---------- RIGHT PANEL (TABLE) ----------
        TableColumn<Bug, Integer> idCol = new TableColumn<>("Bug ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Bug, String> titleCol = new TableColumn<>("Title");
        titleCol.setCellValueFactory(new PropertyValueFactory<>("title"));

        TableColumn<Bug, Integer> sevCol = new TableColumn<>("Severity");
        sevCol.setCellValueFactory(new PropertyValueFactory<>("severity"));

        TableColumn<Bug, Integer> priCol = new TableColumn<>("Priority");
        priCol.setCellValueFactory(new PropertyValueFactory<>("priority"));

        TableColumn<Bug, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<Bug, String> devCol = new TableColumn<>("Assigned To");
        devCol.setCellValueFactory(new PropertyValueFactory<>("assignedTo"));

        table.getColumns().addAll(idCol, titleCol, sevCol, priCol, statusCol, devCol);

        // ---------- MAIN LAYOUT ----------
        BorderPane root = new BorderPane();
        root.setLeft(leftPanel);
        root.setCenter(table);

        Scene scene = new Scene(root, 900, 500);
        stage.setTitle("Professional Bug Tracker");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}