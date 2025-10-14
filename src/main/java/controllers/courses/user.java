package controllers.courses;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.image.Image;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import kong.unirest.json.JSONObject;
import models.Cours;
import models.data;
import services.CoursService;
import services.ReviewService;
import javafx.scene.image.ImageView;

import kong.unirest.HttpResponse;
import kong.unirest.Unirest;


import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import kong.unirest.HttpResponse;
import kong.unirest.Unirest;
import java.io.IOException;

import java.awt.*;
import java.io.File;
import java.sql.SQLException;
import java.net.URL;
import java.util.Optional;
import java.util.ResourceBundle;
//import javafx.scene.media.Media;
//import javafx.scene.media.MediaPlayer;
//import javafx.scene.media.MediaView;
import models.Review;



import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;

import java.io.IOException;

public class user implements Initializable {

    private final CoursService ps = new CoursService();
    private final ReviewService reviewService = new ReviewService();

    @FXML
    private TextArea ContenuCours;

    @FXML
    private TextField DureeCours;

    @FXML
    private AnchorPane form_cours;

    @FXML
    private AnchorPane form_general;

    @FXML
    private AnchorPane main_form;

    @FXML
    private TextField NomCours;

    @FXML
    private ImageView imageCours;

//    @FXML
//    private MediaView videoCours;

    private int test;

    String contenu ;

    @FXML
    public void Close1() {

        javafx.application.Platform.exit();
    }

    @FXML
    public void Minim1() {
        Stage stage = (Stage) main_form.getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    public void ABDO() throws SQLException {
        form_cours.setVisible(true);
        form_general.setVisible(false);

        try {
            Cours cours = ps.afficherABDO();
            test = cours.getIdCours();
            contenu = cours.getContenuCours();
            NomCours.setText(cours.getNomCours());
            ContenuCours.setText(cours.getContenuCours());
            DureeCours.setText(String.valueOf(cours.getDureeCours()));
            data.pathImage = cours.getImageCours();
            loadImage(cours.getImageCours(), imageCours);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    public void BRAS() throws SQLException {
        form_cours.setVisible(true);
        form_general.setVisible(false);

        try {
            Cours cours = ps.afficherBRAS();
            test = cours.getIdCours();
            contenu = cours.getContenuCours();
            NomCours.setText(cours.getNomCours());
            ContenuCours.setText(cours.getContenuCours());
            DureeCours.setText(String.valueOf(cours.getDureeCours()));
            data.pathImage = cours.getImageCours();
            loadImage(cours.getImageCours(), imageCours);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void POITRINE() throws SQLException {
        form_cours.setVisible(true);
        form_general.setVisible(false);

        try {
            Cours cours = ps.afficherPOITRINE();
            test = cours.getIdCours();
            contenu = cours.getContenuCours();
            NomCours.setText(cours.getNomCours());
            ContenuCours.setText(cours.getContenuCours());
            DureeCours.setText(String.valueOf(cours.getDureeCours()));
            data.pathImage = cours.getImageCours();
            loadImage(cours.getImageCours(), imageCours);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void DOS() throws SQLException {
        form_cours.setVisible(true);
        form_general.setVisible(false);

        try {
            Cours cours = ps.afficherDOS();
            test = cours.getIdCours();
            contenu = cours.getContenuCours();
            NomCours.setText(cours.getNomCours());
            ContenuCours.setText(cours.getContenuCours());
            DureeCours.setText(String.valueOf(cours.getDureeCours()));
            data.pathImage = cours.getImageCours();
            loadImage(cours.getImageCours(), imageCours);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void EPAULES() throws SQLException {
        form_cours.setVisible(true);
        form_general.setVisible(false);

        try {
            Cours cours = ps.afficherEPAULES();
            test = cours.getIdCours();
            contenu = cours.getContenuCours();
            NomCours.setText(cours.getNomCours());
            ContenuCours.setText(cours.getContenuCours());
            DureeCours.setText(String.valueOf(cours.getDureeCours()));
            data.pathImage = cours.getImageCours();
            loadImage(cours.getImageCours(), imageCours);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void JAMBES() throws SQLException {
        form_cours.setVisible(true);
        form_general.setVisible(false);

        try {
            Cours cours = ps.afficherJAMBES();
            test = cours.getIdCours();
            contenu = cours.getContenuCours();
            NomCours.setText(cours.getNomCours());
            ContenuCours.setText(cours.getContenuCours());
            DureeCours.setText(String.valueOf(cours.getDureeCours()));
            data.pathImage = cours.getImageCours();
            loadImage(cours.getImageCours(), imageCours);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void retourner() {
        form_cours.setVisible(false);
        form_general.setVisible(true);

        // Effacer les champs et réinitialiser le lecteur vidéo
        NomCours.setText("");
        ContenuCours.setText("");
        DureeCours.setText("");
        data.pathImage = null;
        test=0;
    }

    @FXML
    public void ajouterCommentaire(ActionEvent event) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle(null);
        dialog.setHeaderText(null);
        dialog.setContentText("Tapez votre commentaire:");
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(commentaire -> {
            if (!commentaire.trim().isEmpty()) { // Vérifie si le commentaire n'est pas vide
                try {
                    Review review = new Review();
                    int idCours = test; // Remplacez test par l'identifiant du cours en cours d'affichage
                    review.setIdCours(idCours);
                    review.setContenuCommentaire(commentaire);
                    reviewService.ajouterReview(review);
                    // Mettre à jour l'interface utilisateur ou effectuer toute autre action nécessaire
                } catch (SQLException e) {
                    e.printStackTrace();
                    // Gérer l'erreur
                }
            } else {
                // Afficher un message à l'utilisateur indiquant que le commentaire ne peut pas être vide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Commentaire vide");
                alert.setHeaderText(null);
                alert.setContentText("Le commentaire ne peut pas être vide. Veuillez saisir un commentaire valide.");
                alert.showAndWait();
            }
        });
    }

    @FXML
    public void likeButtonClicked(ActionEvent event) {
        try {
            ps.incrementLikesForCourse(test);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void DislikeButtonClicked(ActionEvent event) {
        try {
            ps.incrementDisLikesForCourse(test);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

//    private void loadVideo(String videoPath, MediaView mediaView) {
//        if (videoPath != null && !videoPath.isEmpty()) {
//            Media media = new Media(new File(videoPath).toURI().toString());
//            MediaPlayer mediaPlayer = new MediaPlayer(media);
//            mediaView.setMediaPlayer(mediaPlayer);
//            mediaPlayer.setAutoPlay(true);
//        } else {
//            mediaView.setMediaPlayer(null);
//        }
//    }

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

    private String translateText(String originalText) {
        try {
            // Make API call to translate the text from French to English
            HttpResponse<String> response = Unirest.post("https://google-translate113.p.rapidapi.com/api/v1/translator/text")
                    .header("content-type", "application/x-www-form-urlencoded")
                    .header("X-RapidAPI-Key", "4f0de85c0cmsh5b1b9877d9e1129p16fda2jsn276a94adfbb9")
                    .header("X-RapidAPI-Host", "google-translate113.p.rapidapi.com")
                    .field("from", "fr") // Translate from French
                    .field("to", "en") // Translate to English
                    .field("text", originalText)
                    .asString();

            // Check if the API call is successful and the translated text is not empty
            if (response.isSuccess() && response.getBody() != null && !response.getBody().isEmpty()) {
                // Get the translated text
                JSONObject jsonResponse = new JSONObject(response.getBody());
                String translatedText = jsonResponse.getString("trans");

                // Return the translated text
                return translatedText;
            } else {
                // Handle API call failure or empty translation
                System.err.println("Translation API Error: " + response.getStatusText());
                // You can show an error message to the user here
            }
        } catch (Exception e) {
            // Handle exceptions
            System.err.println("Translation API Exception occurred: " + e.getMessage());
            // You can show an error message to the user here
        }
        return originalText; // Return the original text if translation fails
    }



    @FXML
    void translateSelectedCours(ActionEvent event) {

        if ( contenu != null) {
            // Extract the text to translate (assuming you want to translate the article body)
            String originalText = contenu;

            // Perform translation
            String translatedText = translateText(originalText);
            ContenuCours.setText(translatedText);
        }
    }


    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

    }
}
