package controllers.partenariat;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.Window;
import models.AvisPartenariat;
import services.ServiceAvisPartenariat;


import java.io.IOException;

public class AfficherAvisAdmin
{
    @FXML
    private ListView<AvisPartenariat> listview;

    @FXML
    void retour(ActionEvent event) {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/partenariat/gestion-partenariat-admin.fxml"));
        Parent root= null;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#content_area");

        // Vider la pane et afficher le contenu de
        contentArea.getChildren().clear();
        contentArea.getChildren().add(root);

        //Window current=listview.getScene().getWindow();
        //((Stage)current).close();
        //Stage stage=new Stage();
        //stage.setScene(new Scene(root));
        //stage.setTitle("MR BEAST");
        //stage.show();
    }
    ServiceAvisPartenariat serviceAvisPartenariat=new ServiceAvisPartenariat();

    @FXML
    public void initialize() {
        listview.setItems(FXCollections.observableArrayList(serviceAvisPartenariat.afficher()));
    }

}