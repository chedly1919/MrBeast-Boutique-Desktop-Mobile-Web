package tests;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestFX extends Application {

    public static Stage stage = null;
    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root;
       // root = new FXMLLoader(getClass().getResource("/login.fxml"));
      root =   FXMLLoader.load(getClass().getResource("/login.fxml"));
        //Parent root = loader.load();
        Scene scene = new Scene(root);
        primaryStage.setTitle("Login");
        primaryStage.setScene(scene);
        TestFX.stage = primaryStage;
        primaryStage.show();

    }

    public static void main(String[] args) {
        launch(args);
    }
}
