package controllers.produits;

import com.sun.glass.events.MouseEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import tests.TestFX;

import java.io.IOException;

public class categoriesController {

//    @FXML
//    void showProductsPage(javafx.scene.input.MouseEvent mouseEvent) throws IOException {
//        TestFX main = new TestFX();
//        try {
//            // main.showProductsForCat1();
//            main.showProductsPage();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

    @FXML
    void showProductsPageForCat1(javafx.scene.input.MouseEvent mouseEvent) throws IOException {
        TestFX main = new TestFX();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/produits/produits.fxml"));
            Parent root = loader.load();
            ProductsPageController controller = loader.getController();

            controller.setNomc("Men");
            Scene scene = new Scene(root);

            Stage primaryStage;
            primaryStage = new Stage();
            primaryStage.setTitle("products Page");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @FXML
    void showProductsPageForCat2(javafx.scene.input.MouseEvent mouseEvent) throws IOException {
        TestFX main = new TestFX();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/produits/produits.fxml"));
            Parent root = loader.load();
            ProductsPageController controller = loader.getController();

            controller.setNomc("Woman");
            Scene scene = new Scene(root);

            Stage primaryStage;
            primaryStage = new Stage();
            primaryStage.setTitle("products Page");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @FXML
    void showProductsPageForCat3(javafx.scene.input.MouseEvent mouseEvent) throws IOException {
        TestFX main = new TestFX();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/produits/produits.fxml"));
            Parent root = loader.load();
            ProductsPageController controller = loader.getController();

            controller.setNomc("Equipments");
            Scene scene = new Scene(root);

            Stage primaryStage;
            primaryStage = new Stage();
            primaryStage.setTitle("products Page");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }@FXML
    void showProductsPageForCat4(javafx.scene.input.MouseEvent mouseEvent) throws IOException {
        TestFX main = new TestFX();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/produits/produits.fxml"));
            Parent root = loader.load();
            ProductsPageController controller = loader.getController();

            controller.setNomc("Supplements");
            Scene scene = new Scene(root);

            Stage primaryStage;
            primaryStage = new Stage();
            primaryStage.setTitle("products Page");
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
