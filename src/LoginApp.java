import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginApp extends Application {

    @Override
    public void start(Stage stage) {

        TextField userField = new TextField();
        userField.setPromptText("Username");

        PasswordField passField = new PasswordField();
        passField.setPromptText("Password");

        Button loginBtn = new Button("Login");

        Label msg = new Label();

        loginBtn.setOnAction(e -> {
            String user = userField.getText();
            String pass = passField.getText();

            if (user.equals("admin") && pass.equals("123")) {
                stage.close();
                new MainApp().start(new Stage());
            } else {
                msg.setText("Invalid login!");
            }
        });

        VBox root = new VBox(10, userField, passField, loginBtn, msg);
        Scene scene = new Scene(root, 300, 200);

        stage.setTitle("Bug Tracker Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}