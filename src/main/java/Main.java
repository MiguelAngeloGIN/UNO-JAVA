import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.util.Objects;


public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        try {
            Parent root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/fxml/mainMenu.fxml")));
            Scene scene = new Scene(root, Color.RED);

            Image icon = new Image(
                    Objects.requireNonNull(getClass().getResourceAsStream("/images/icon.png"))
            );

            primaryStage.getIcons().add(icon);
            primaryStage.setTitle("Main menu");
            primaryStage.setFullScreen(true);

            String css = Objects.requireNonNull(this.getClass().getResource("/css/style.css")).toExternalForm();
            scene.getStylesheets().add(css);

            primaryStage.setScene(scene);
            primaryStage.show();
            System.out.println("Width: " + scene.getWidth());
            System.out.println("Height: " + scene.getHeight());
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
