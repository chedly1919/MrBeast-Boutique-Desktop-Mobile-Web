package controllers.produits;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import models.Produit;
import models.data;
import services.ProduitService;
import tests.TestFX;

import java.awt.*;
import java.awt.Button;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.util.*;
import java.util.List;
import java.util.function.Predicate;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
public class produitController implements Initializable {
    ProduitService ps = new ProduitService();


    public static int idP;
    public static String nom ;
    @FXML
    private TableColumn<Produit, String> descriptionColumn;

    @FXML
    private TextField descriptionp;
    @FXML
    private TableColumn<Produit, Integer> promotion;
    @FXML
    private TableColumn<Produit, Integer> idColumn;

    @FXML
    private TextField id_produit;
    @FXML
    private TableColumn<Produit, String> nomColumn;

    @FXML
    private TextField nomp;

    @FXML
    private TableColumn<Produit, Double> prixColumn;

    @FXML
    private TextField prixp;

    @FXML
    private TableColumn<Produit, Integer> stockColumn;

    @FXML
    private TextField stockp;

    @FXML
    private TableView<Produit> tablep;
    private Image image;
    @FXML
    private ImageView dashimageview;
    @FXML
    private TextField rech;
    @FXML
    private Button importbtn;
    private static final String CHARSET = "UTF-8";
    private static final String FILE_FORMAT = "png";

    @FXML
    private TableColumn<Produit, String> nomcColumn;

    private String nomc;

    @FXML
    private AnchorPane main_form;

    @FXML
    private ComboBox<String> comboBox;
    ProduitService produitService = new ProduitService();

    @FXML
    void rech(ActionEvent event) throws SQLException {
        List<Produit> userList = ps.afficher();
        ObservableList<Produit> prodData = FXCollections.observableArrayList(userList);
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id_produit"));
        nomColumn.setCellValueFactory(new PropertyValueFactory<>("nomp"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("descriptionp"));
        prixColumn.setCellValueFactory(new PropertyValueFactory<>("prixp"));

        // Ensure that the property name matches the field name in your Panier class
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stockp"));
        nomcColumn.setCellValueFactory(new PropertyValueFactory<>("nomc"));
        promotion.setCellValueFactory(new PropertyValueFactory<>("promotion"));




//tableview.setItems(observablelist);

        FilteredList<Produit> filtredData= new FilteredList<>(prodData, b ->true);
        rech.textProperty().addListener((observable,oldValue,newValue) -> {
            Predicate<? super Produit> Reservation;
            filtredData.setPredicate((Produit user) -> {
                if (newValue == null || newValue.isEmpty()){
                    return true;
                }

                String lowerCaseFilter = newValue.toLowerCase();
                if( user.getNomp().toLowerCase().contains(lowerCaseFilter)){
                    return true;
                }
                else if (String.valueOf(user.getPrixp()).toLowerCase().contains(lowerCaseFilter)) {
                    return true; // Filter matches last name.
                }

                else
                    return false;
            } );
        });
// 3. Wrap the FilteredList in a SortedList.
        SortedList<Produit> sortedData = new SortedList<>(filtredData);

// 4. Bind the SortedList comparator to the TableView comparator.
//       Otherwise, sorting the TableView would have no effect.
        sortedData.comparatorProperty().bind(tablep.comparatorProperty());

// 5. Add sorted (and filtered) data to the table.
        tablep.setItems(sortedData);

    }

    @FXML
    void ajouterProduit(javafx.event.ActionEvent actionEvent) {

        try {
            // Vérification de la saisie pour chaque champ
            if (nomp.getText().isEmpty() || descriptionp.getText().isEmpty() ||
                    prixp.getText().isEmpty() || stockp.getText().isEmpty() ||
                    data.path == null || nomc.isEmpty()) {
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
                    Integer.parseInt(id_produit.getText()),
                    nomp.getText(),
                    descriptionp.getText(),
                    prix,
                    Integer.parseInt(stockp.getText()),
                    data.path,
                    nomc
            ));

            // Réinitialiser les champs à une chaîne vide
            id_produit.setText("");
            nomp.setText("");
            descriptionp.setText("");
            prixp.setText("");
            stockp.setText("");
            data.path = null;
            dashimageview.setImage(null);
            nomc = "";
            comboBox.setValue("");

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
        openFile.getExtensionFilters().add(new FileChooser.ExtensionFilter("Open image file", "*png", "*jpg", ".mp4"));
        File file = openFile.showOpenDialog(main_form.getScene().getWindow());
        if (file != null) {
            data.path = file.getAbsolutePath();
            image = new Image(file.toURI().toString(), 200, 140, false, true);
            dashimageview.setImage(image);
        }



    }


    public void refreshTableView() {
        try {
            List<Produit> userList = ps.afficher();
            ObservableList<Produit> observableList = FXCollections.observableArrayList(userList);
            tablep.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // You can initialize the ComboBox or set event handlers here
        comboBox.setOnAction(event -> {
            this.nomc=comboBox.getValue();
        });
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id_produit"));
        nomColumn.setCellValueFactory(new PropertyValueFactory<>("nomp"));
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("descriptionp"));
        prixColumn.setCellValueFactory(new PropertyValueFactory<>("prixp"));

        // Ensure that the property name matches the field name in your Panier class
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stockp"));
        nomcColumn.setCellValueFactory(new PropertyValueFactory<>("nomc"));
        promotion.setCellValueFactory(new PropertyValueFactory<>("promotion"));

        refreshTableView();
    }

    @FXML
    void updateproduit(javafx.event.ActionEvent actionEvent) {
        try {
            // Vérification de la saisie pour chaque champ
            if (nomp.getText().isEmpty() || descriptionp.getText().isEmpty() ||
                    prixp.getText().isEmpty() || stockp.getText().isEmpty() ||
                    data.path == null || nomc.isEmpty()) {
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
                // Afficher un message d'erreur si lee prix n'est pas un nombre valide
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
                produitToUpdate.setNomc(nomc);


                ps.modifier(produitToUpdate);

                nomp.setText("");
                descriptionp.setText("");
                prixp.setText("");
                stockp.setText("");
                data.path = null;
                dashimageview.setImage(null);
                nomc="";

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
                ps.supprimer(selectedUser.getId_produit());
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
            nomc= String.valueOf(clickedUser.getNomc());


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



    //    @FXML
//    private void goToCategoriesPage(javafx.event.ActionEvent actionEvent ) {
//        try {
//            // Load the FXML file
//            FXMLLoader loader = new FXMLLoader(getClass().getResource("/categories.fxml"));
//            Parent root = loader.load();
//
//            // Create a new scene
//            Scene scene = new Scene(root);
//
//            // Access the current stage
//            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
//
//            // Set the scene to the stage
//            stage.setScene(scene);
//            stage.show();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
//
//    }
    @FXML
    private void goToSecondPage(javafx.event.ActionEvent event) throws IOException {
        //TestFX main = new TestFX();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/produits/categories.fxml"));
        Parent root = loader.load();

        // Créer une nouvelle scène
        Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#content_area");

        // Vider la pane et afficher le contenu de
        contentArea.getChildren().clear();
        contentArea.getChildren().add(root);
    }



    @FXML
    void promotion(ActionEvent event) throws SQLException {
        idP = tablep.getSelectionModel().getSelectedItem().getId_produit();
        nom =tablep.getSelectionModel().getSelectedItem().getNomp();
        Parent root;
        try {
            root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/produits/promotion.fxml")));
            Stage myWindow = new Stage();
            Scene sc = new Scene(root);
            myWindow.setScene(sc);
            myWindow.setTitle("Promotion");
            //myWindow.setFullScreen(true);
            myWindow.show();
        } catch (IOException ex) {
            Logger.getLogger(produitController.class.getName()).log(Level.SEVERE, null, ex);
        }


    }




    @FXML
    void qrCode(ActionEvent event) {
        Produit e=  tablep.getSelectionModel().getSelectedItem();
        try {
            String data = "Nom :"+e.getNomp()+" description : "+e.getDescriptionp()+"Prix :"+e.getPrixp(); // Votre texte ou données à encoder dans le code QR
            String filePath = "C:\\Users\\MSI\\Desktop\\QrCodes\\"+e.getNomp()+".png"; // Chemin du fichier de sortie
            int width = 300; // Largeur du code QR en pixels
            int height = 300; // Hauteur du code QR en pixels

            generateQRCode(data, filePath, width, height);
            System.out.println("Code QR généré avec succès !");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void generateQRCode(String data, String filePath, int width, int height) throws IOException, WriterException {
        Map<EncodeHintType, Object> hintMap = new HashMap<>();
        hintMap.put(EncodeHintType.CHARACTER_SET, CHARSET);

        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, width, height, hintMap);

        File outputFile = new File(filePath);
        MatrixToImageWriter.writeToFile(bitMatrix, FILE_FORMAT, outputFile);
    }



    @FXML
    void stat(ActionEvent event) {
        Parent root;
        try {
            root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/produits/Statistique.fxml")));
            Stage myWindow = new Stage();
            Scene sc = new Scene(root);
            myWindow.setScene(sc);
            myWindow.setTitle("Statistique");
            //myWindow.setFullScreen(true);
            myWindow.show();
        } catch (IOException ex) {
            Logger.getLogger(produitController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }


}





