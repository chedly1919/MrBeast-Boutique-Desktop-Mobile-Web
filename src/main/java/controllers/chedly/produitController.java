package controllers.chedly;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import models.Produit;
import models.data;
import services.ProduitService;

import java.awt.*;
import java.io.File;
import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class produitController implements Initializable {
    ProduitService ps =new ProduitService();

    @FXML
    private TableColumn<Produit, String> descriptionColumn;

    @FXML
    private TextField descriptionp;

    @FXML
    private TableColumn<Produit,Integer> idColumn;

    @FXML
    private TextField id_produit;
    @FXML
    private TableColumn<Produit, String> nomColumn;

    @FXML
    private TextField nomp;

    @FXML
    private TableColumn<Produit,Double> prixColumn;

    @FXML
    private TextField prixp;

    @FXML
    private TableColumn<Produit,Integer> stockColumn;

    @FXML
    private TextField stockp;

    @FXML
    private TableView<Produit> tablep;
    private Image image;
    @FXML
    private ImageView dashimageview;
    @FXML
    private Button importbtn;


    @FXML
    private TableColumn<Produit, String> nomcColumn;
    @FXML
    private TextField nomc;

    @FXML
    private AnchorPane main_form;



    @FXML
    void ajouterProduit(javafx.event.ActionEvent actionEvent) {

        try {
            // Vérification de la saisie pour chaque champ
            if (nomp.getText().isEmpty() || descriptionp.getText().isEmpty() ||
                    prixp.getText().isEmpty() || stockp.getText().isEmpty() ||
                    data.path==null || nomc.getText().isEmpty()) {
                // Afficher un message d'erreur si l'un des champs est vide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Veuillez remplir tous les champs.");
                alert.showAndWait();
                return; // Sortir de la méthode si un champ est vide
            }

            // Vérification si le prix est un double valide
            double prix;
            try {
                prix = Double.parseDouble(prixp.getText());
            } catch (NumberFormatException ex) {
                // Afficher un message d'erreur si le prix n'est pas un nombre valide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Le prix doit être un nombre valide.");
                alert.showAndWait();
                return; // Sortir de la méthode si le prix n'est pas valide
            }

            // Ajouter le produit si toutes les vérifications passent
            ps.ajouter(new Produit(

                    nomp.getText(),
                    descriptionp.getText(),
                    prix,
                    Integer.parseInt(stockp.getText()),
                    data.path,
                    nomc.getText()
            ));

            // Réinitialiser les champs à une chaîne vide
            nomp.setText("");
            descriptionp.setText("");
            prixp.setText("");
            stockp.setText("");
            data.path=null;
            dashimageview.setImage(null);
            nomc.setText("");

            refreshTableView();

            Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
            successAlert.setTitle("Success");
            successAlert.setContentText("L'ajout a été effectué avec succès.");
            successAlert.showAndWait();
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
    @FXML
    void importbtn() {
        FileChooser openFile = new FileChooser();
        openFile.getExtensionFilters().add(new FileChooser.ExtensionFilter("Open image file","*png","*jpg","*.mp4"));
        File file = openFile.showOpenDialog(main_form.getScene().getWindow());
        if(file != null)
        {
            data.path = file.getAbsolutePath();
            image = new Image(file.toURI().toString(),200,140,false,true);
            dashimageview.setImage(image);
        }


    }


    private void refreshTableView() {
        try {
            List<Produit> userList = ps.afficher();
            ObservableList<Produit> observableList = FXCollections.observableArrayList(userList);
            tablep.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public void initialize(URL url, ResourceBundle resourceBundle) {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id_produit"));
        nomColumn.setCellValueFactory(new PropertyValueFactory<>("nomp"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("descriptionp"));
        prixColumn.setCellValueFactory(new PropertyValueFactory<>("prixp"));

        // Ensure that the property name matches the field name in your Panier class
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stockp"));
        nomcColumn.setCellValueFactory(new PropertyValueFactory<>("nomc"));

        refreshTableView();
    }
    @FXML
    void updateproduit(javafx.event.ActionEvent actionEvent) {
        try {
            // Vérification de la saisie pour chaque champ
            if (nomp.getText().isEmpty() || descriptionp.getText().isEmpty() ||
                    prixp.getText().isEmpty() || stockp.getText().isEmpty() ||
                    data.path==null || nomc.getText().isEmpty()) {
                // Afficher un message d'erreur si l'un des champs est vide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Veuillez remplir tous les champs.");
                alert.showAndWait();
                return;
            }

            // Vérification si le prix est un double valide
            double prix;
            try {
                prix = Double.parseDouble(prixp.getText());
            } catch (NumberFormatException ex) {
                // Afficher un message d'erreur si la durée n'est pas un nombre valide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Le prix doit être un nombre valide.");
                alert.showAndWait();
                return; //
            }

            Produit produitToUpdate = tablep.getSelectionModel().getSelectedItem();
            if (produitToUpdate != null) {
                produitToUpdate.setNomp(nomp.getText());
                produitToUpdate.setDescriptionp(descriptionp.getText());
                produitToUpdate.setPrixp(prix);
                produitToUpdate.setStockp(Integer.parseInt(stockp.getText()));

                produitToUpdate.setImagep(data.path);
                produitToUpdate.setNomc(nomc.getText());


                ps.modifier(produitToUpdate);

                nomp.setText("");
                descriptionp.setText("");
                prixp.setText("");
                stockp.setText("");
                data.path=null;
                dashimageview.setImage(null);
                nomc.setText("");

                refreshTableView();

                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Success");
                successAlert.setContentText("La mise à jour a été effectuée avec succès.");
                successAlert.showAndWait();
            }
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }


    }
    @FXML
    void supprimerProduit(javafx.event.ActionEvent actionEvent) {
        Produit selectedUser = tablep.getSelectionModel().getSelectedItem();
        if (selectedUser != null) {
            try {
                ps.supprimerP(selectedUser);
                refreshTableView();
            } catch (SQLException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setContentText("Please select a user to remove.");
            alert.showAndWait();
        }

    }
    @FXML
    void rowClicked(javafx.scene.input.MouseEvent mouseEvent) {
        Produit clickedUser = tablep.getSelectionModel().getSelectedItem();
        if (clickedUser != null) {
            id_produit.setText(String.valueOf(clickedUser.getId_produit()));
            nomp.setText(clickedUser.getNomp());
            descriptionp.setText(String.valueOf(clickedUser.getDescriptionp()));
            prixp.setText(String.valueOf(clickedUser.getPrixp()));
            stockp.setText(String.valueOf(clickedUser.getStockp()));
            data.path = clickedUser.getImagep();
            nomc.setText(String.valueOf(clickedUser.getNomc()));

            loadImage(clickedUser.getImagep(), dashimageview);



        }
    }
    private void loadImage(String imagePath, ImageView imageView) {
        if (imagePath != null && !imagePath.isEmpty()) {
            File file = new File(imagePath);
            if (file.exists()) {
                javafx.scene.image.Image image = new Image(file.toURI().toString());
                imageView.setImage(image);
            } else {
                imageView.setImage(null);
            }
        } else {
            imageView.setImage(null);
        }
    }

}




