package controllers.chedly;

import controllers.chedly.GuiCommandController;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.Panier;
import models.Produit;
import services.PanierService;
import services.ProduitService;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Date;
import java.util.EventObject;
import java.util.List;



public class PanierController {
    @FXML
    private Button confirmerV;

    @FXML
    private ScrollPane Scrollpa;

    @FXML
    private ImageView imageaffp;

    @FXML
    private GridPane gridpa;

    @FXML
    private ImageView imgvisa;

    @FXML
    private Label totalPa;

    private Panier selectedProduit;

    private PanierService pas = new PanierService();
    static Panier pa;
    List<Panier> paniers =  pas.afficher();

    private ProduitService ps = new ProduitService();
    Panier finalPanier;

    Date utilDate = new Date();
    java.sql.Date sqlDate = new java.sql.Date(utilDate.getTime());

    public PanierController() throws SQLException {
    }


    public void initialize() {
        setPanierGridPaneList();
    }

    private void setPanierGridPaneList() {
        int rowIndex = 0;
        int colIndex = 0;

        for (Panier panier : paniers) {
            HBox panierHBox = createPanierHBox(panier);
            panierHBox.setMargin(panierHBox, new Insets(20, 60, 50, 0));

            gridpa.add(panierHBox, colIndex, rowIndex);

            colIndex++;
            if (colIndex == 1) {  // Changez 3 selon le nombre d'éléments que vous voulez afficher par ligne
                colIndex = 0;
                rowIndex++;
            }
        }
    }



    private HBox createPanierHBox(Panier panier) {
        HBox hbox = new HBox(50);  // Espace horizontal entre chaque activité dans une ligne
        hbox.setPrefSize(609, 124);  // Dimensions spécifiques

        // VBox pour chaque Panier
        VBox vbox = new VBox();

        String nompp = panier.getNomProduit();

        // Check if the image path is not null or empty
        String imagePath = ps.getImageFromNomProduit(nompp);
        Image image = (imagePath != null && !imagePath.isEmpty())
                ? new Image(new File(imagePath).toURI().toString())
                : new Image("/default-image.jpg"); // Provide a default image path

        ImageView imageView = new ImageView(image);
        imageView.setFitHeight(100); // Set the height of the image
        imageView.setFitWidth(100); // Set the width of the image

        // Label pour afficher le nom du panier
        Label nomLabel = new Label(nompp);

        double prixpp = panier.getPrix();
        System.out.println(prixpp);
        // Label pour afficher le prix du panier
        Label prixLabel = new Label(Double.toString(prixpp) + "dt");
        Label quantiteLabel = new Label("Quantité : " + Integer.toString(panier.getQuantite()));

        // Calculate the total price for all paniers
        double total = paniers.stream().mapToDouble(Panier::getPrix).sum();
        totalPa.setText(Double.toString(total));

        // Ajoutez l'ImageView et les Labels à la VBox
        vbox.getChildren().addAll(imageView, nomLabel, prixLabel, quantiteLabel);

        // Si la liste de paniers n'est pas vide, ajoutez un bouton de suppression
        if (!paniers.isEmpty()) {
            Button affichageButton = new Button("Supprimer");
            finalPanier = panier;
            affichageButton.setOnAction(event -> {
                selectedProduit = finalPanier;
                pas.supprimer(selectedProduit);
                System.out.println(selectedProduit + " supprimé du panier  ");

                try {
                    FXMLLoader loader = new FXMLLoader(getClass().getResource("/Panier.fxml"));
                    Parent root = loader.load();
                    // Obtenir le contrôleur de la nouvelle interface
                    PanierController panierController = loader.getController();

                    // Créer une nouvelle scène
                    Scene scene = new Scene(root);

                    // Configurer la nouvelle scène dans une nouvelle fenêtre
                    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                    stage.setScene(scene);

                    // Afficher la nouvelle fenêtre
                    stage.show();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            });
            affichageButton.getStyleClass().add("round-buttonMenu1");
            affichageButton.getStyleClass().add("button-vbox");

            // Créer une nouvelle VBox pour le bouton de suppression
            VBox buttonVBox = new VBox(affichageButton);
            //VBox.setMargin(buttonVBox, new Insets(0, 400, 0, -400)); // Ajustez les valeurs selon vos besoins

            buttonVBox.setAlignment(Pos.CENTER_RIGHT);

            // Ajouter la VBox du bouton de suppression à la HBox
            hbox.getChildren().addAll(vbox, buttonVBox);
        } else {
            // Si la liste de paniers est vide, ajoutez simplement la VBox contenant l'ImageView et les Labels à la HBox
            hbox.getChildren().add(vbox);
        }

        return hbox;
    }

    @FXML
    void confirmerV(javafx.event.ActionEvent event) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/chedly/GuiCommand.fxml"));
        Parent root = loader.load();
        GuiCommandController guiCommandController = loader.getController();
        // Pass the total to the GuiCommandController
        guiCommandController.setTotal(totalPa.getText());
        guiCommandController.setPanier(finalPanier);
        System.out.println(finalPanier);

        Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#content_area");

        // Vider la pane et afficher le contenu de
        contentArea.getChildren().clear();
        contentArea.getChildren().add(root);
    }


    @FXML
    void accueil(javafx.event.ActionEvent actionEvent) throws IOException{
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/AccueilProduit.fxml"));
        Parent root = loader.load();

        // Créer une nouvelle scène
        Scene scene = new Scene(root);

        // Configurer la nouvelle scène dans une nouvelle fenêtre
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Buvette");

        // Afficher la nouvelle fenêtre
        stage.show();
    }

    @FXML
    void activité(ActionEvent event) {

    }

    @FXML
    void compte(ActionEvent event) {

    }

    @FXML
    void reclamation(ActionEvent event) {

    }

    @FXML
    public void restaurant(javafx.event.ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ListerProduit.fxml"));
        Parent root = loader.load();

        // Créer une nouvelle scène
        Scene scene = new Scene(root);

        // Configurer la nouvelle scène dans une nouvelle fenêtre
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Buvette");

        // Afficher la nouvelle fenêtre
        stage.show();
    }

    @FXML
    void tournois(ActionEvent event) {

    }


    public void panier(MouseEvent mouseEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Panier.fxml"));
        Parent root = loader.load();

        // Créer une nouvelle scène
        Scene scene = new Scene(root);

        // Obtenir la source de l'événement
        Node source = (Node) mouseEvent.getSource();

        // Configurer la nouvelle scène dans une nouvelle fenêtre
        Stage stage = (Stage) source.getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Buvette");

        // Afficher la nouvelle fenêtre
        stage.show();
    }




}
