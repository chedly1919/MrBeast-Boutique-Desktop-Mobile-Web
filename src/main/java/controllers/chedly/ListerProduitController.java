package controllers.chedly;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import models.Panier;
import models.Produit;
import services.ProduitService;
import services.PanierService;

import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

public class ListerProduitController {

    @FXML
    private Button accueil;

    @FXML
    private Button activité;

    @FXML
    private Button ajoutpanier;

    @FXML
    private Button buvette;

    @FXML
    private Button compte;

    @FXML
    private GridPane grid;

    @FXML
    private AnchorPane menu;

    @FXML
    private Button moinsqte;

    @FXML
    private Label nompr;

    @FXML
    private Button plusqte;

    @FXML
    private Label prixpr;

    @FXML
    private Label qtelb;

    @FXML
    private Label qteproduit;

    @FXML
    private Button recherchep;

    @FXML
    private Button reclamation;

    @FXML
    private ScrollPane scroll;

    @FXML
    private ImageView showpanier;

    @FXML
    private ImageView imageaffp;

    @FXML
    private Label totalclabel;

    @FXML
    private Button tournois;

    @FXML
    private Label prixpAf;

    @FXML
    private Label nompAf;

    @FXML
    private Label descrpAf1;

    @FXML
    private Label refpAf;

    @FXML
    private AnchorPane menu_formA;

    private File selectedFile;

    static Produit selectedProduit;

    private ProduitService ps = new ProduitService();
    List<Produit> produits = ps.afficher();
    //Produit produit = new Produit();

    private Panier panier;
    private PanierService pas = new PanierService();

    private int va =0;

    public ListerProduitController() throws SQLException {
    }

    public void initialize(){

        setProduitGridPaneList();
    }
    private void setProduitGridPaneList( ) {
        VBox mainVBox = new VBox(60);  // Espace vertical entre chaque ligne
        mainVBox.setPadding(new Insets(100));  // Marge autour du VBox principal

        HBox currentHBox = new HBox(100);  // Espace horizontal entre chaque activité dans une ligne
        for (Produit produit : produits) {
            VBox vbox = createProduitVBox(produit);

            currentHBox.getChildren().add(vbox);

            // Créer une nouvelle ligne après chaque 3 activités
            if (currentHBox.getChildren().size() == 3) {
                mainVBox.getChildren().add(currentHBox);
                currentHBox = new HBox(100);
            }
        }

        // Ajouter la dernière ligne si elle n'est pas complète
        if (!currentHBox.getChildren().isEmpty()) {
            mainVBox.getChildren().add(currentHBox);
        }

        // Ajouter le VBox principal à votre conteneur parent (ScrollPane)
        scroll.setContent(mainVBox);
    }

    private VBox createProduitVBox(Produit produit) {
        VBox vbox = new VBox();

        Label nomLabel = new Label(produit.getNomp());
        Label prixLabel = new Label(Double.toString(produit.getPrixp()) + "dt");
        ImageView imageView = new ImageView();

        try {
            Image image = new Image(new File(produit.getImagep()).toURI().toString());
            imageView.setImage(image);
            imageView.setFitWidth(200);  // largeur
            imageView.setFitHeight(200); // hauteur
        } catch (Exception e) {
            e.printStackTrace();
        }

        vbox.getChildren().addAll(imageView, nomLabel, prixLabel);

        // Ajouter un bouton affichage
        if (produit.getStockp() != 0) {
            Button affichageButton = new Button("Voir");
            affichageButton.setOnAction(event -> {
                selectedProduit = produit;
                System.out.println("Produit sélectionné : " + selectedProduit);

                nompAf.setText("" + selectedProduit.getNomp());
                prixpAf.setText(selectedProduit.getPrixp() + "   dt");
                descrpAf1.setText("" + selectedProduit.getDescriptionp());
                Image image = new Image(new File(selectedProduit.getImagep()).toURI().toString());
                imageaffp.setImage(image);
            });
            affichageButton.getStyleClass().add("round-buttonMenu1");

            vbox.getChildren().add(affichageButton);

            ajoutpanier.setOnAction(event -> {
                try {
                    if (selectedProduit == null) {
                        // Aucun produit sélectionné, afficher un message d'erreur
                        Alert alert = new Alert(Alert.AlertType.ERROR);
                        alert.setTitle("Erreur");
                        alert.setHeaderText(null);
                        alert.setContentText("Veuillez choisir un produit");
                        alert.showAndWait();
                    } else {
                        int quantite = Integer.parseInt(qteproduit.getText());
                        Double total = quantite * selectedProduit.getPrixp();
                        totalclabel.setText(total + "dt");
                        Panier pa = new Panier(selectedProduit.getNomp(), quantite, "confirmé", total);
                        pas.ajouter(pa);
                        System.out.println("Ajout au panier effectué avec succès ");
                    }
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
            });
        }
        vbox.setAlignment(Pos.CENTER);
        return vbox;
    }


    @FXML
    void accueil(ActionEvent event) {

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
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/AccueilProduit.fxml"));
        Parent root = loader.load();

        // Créer une nouvelle scène
        Scene scene = new Scene(root);

        // Configurer la nouvelle scène dans une nouvelle fenêtre
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("MrBesat");

        // Afficher la nouvelle fenêtre
        stage.show();
    }


    @FXML
    void tournois(ActionEvent event) {

    }

    /*---------------------controller quantité----------------------------------------------------------------*/
    @FXML
    void getqteproduit(ActionEvent event) {

        plusqte.setOnAction(this::plusqte);

        StackPane root = new StackPane();
        //root.getChildren().add(plusqte);
        root.getChildren().addAll(plusqte, qteproduit);
        Scene scene = new Scene(root, 300, 250);
    }

    @FXML
    void moinsqte(ActionEvent event) {
        if (va > 1) {
            va--;
            System.out.println("Quantité : " + va);
            qteproduit.setText(String.valueOf(va));
        }
    }

    @FXML
    void plusqte(ActionEvent event) {
        va++;
        System.out.println("Quantité : " + va);
        qteproduit.setText(String.valueOf(va));
    }


    @FXML
    void recherchep(javafx.event.ActionEvent actionEvent) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/Panier.fxml"));
        Parent root = loader.load();


        // Créer une nouvelle scène
        Scene scene = new Scene(root);

        // Configurer la nouvelle scène dans une nouvelle fenêtre
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("MrBeast");

        // Afficher la nouvelle fenêtre
        stage.show();
    }

}
