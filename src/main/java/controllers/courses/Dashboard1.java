package controllers.courses;



import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.FileOutputStream;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;

import models.Cours;
import utils.MyDataBase;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.sql.*;
import java.util.Properties;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;

import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import models.Cours;
import models.Review;
import models.data;
import services.CoursService;
import javafx.scene.image.ImageView;
import com.itextpdf.text.Document;
import java.io.FileOutputStream;




import java.io.File;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.stream.Collectors;

//import javafx.scene.media.Media;
//import javafx.scene.media.MediaPlayer;
//import javafx.scene.media.MediaView;
import services.ReviewService;




public class Dashboard1 implements Initializable {

    private final CoursService ps = new CoursService();

    private final ReviewService rs = new ReviewService();

    private CoursService.EmailSender emailSender = new CoursService.EmailSender();




    String mailll = "chedlybahles12@gmail.com";


    ObservableList<Cours> datalist;

    @FXML
    private TableColumn<Cours, String> Cours_col_description;

    @FXML
    private TableColumn<Cours, Double> Cours_col_duree;

    @FXML
    private TableColumn<Cours, Integer> Cours_col_id;

    @FXML
    private TableColumn<Cours, Integer> Cours_col_Dislike;

    @FXML
    private TableColumn<Cours, Integer> Cours_col_Like;

    @FXML
    private TableColumn<Cours, String> Cours_col_nom;

    @FXML
    private TableColumn<Cours, String> Cours_col_contenu;

    @FXML
    private TableColumn<Review, String> Commentaire_col_contenu;

    @FXML
    private TableColumn<Review, Integer> Commentaire_col_idCommentaire;

    @FXML
    private TableColumn<Review, Integer> Commentaire_col_idCours;

    @FXML
    private TextArea ContenuCours;

    @FXML
    private TextArea DescriptionCours;

    @FXML
    private TextField DureeCours;

    @FXML
    private AnchorPane main_form;

    @FXML
    private TextField nomCours;

//    @FXML
//    private MediaView dashviewvideo;

    @FXML
    private TextField searchField;

    @FXML
    private ComboBox<String> Tri;

    @FXML
    private ImageView dashviewimage;

    @FXML
    private TableView<Cours> tableCours;

    @FXML
    private TableView<Review> tableCommentaire;

    @FXML
    private AnchorPane cours_form;

    @FXML
    private AnchorPane reviews_form;

    @FXML
    private TextArea ContenuCommentaire;

    @FXML
    private BarChart<String, Integer> barchart;

    @FXML
    private BarChart<String, Integer> barchart1;

    private Image image;

    private List<Cours> sortedCours;


    @FXML
    public void Close() {

        javafx.application.Platform.exit();
    }

    @FXML
    public void Minim() {
        Stage stage = (Stage) main_form.getScene().getWindow();
        stage.setIconified(true);
    }

    @FXML
    public void coursbtn() throws SQLException {
        cours_form.setVisible(true);
        reviews_form.setVisible(false);
    }

    @FXML
    public void reviewsbtn() throws SQLException {
        cours_form.setVisible(false);
        reviews_form.setVisible(true);
    }

    @FXML
    void ajoutercours() {
        try {
            // Vérification de la saisie pour chaque champ
            if (nomCours.getText().isEmpty() || DescriptionCours.getText().isEmpty() ||
                    ContenuCours.getText().isEmpty() || DureeCours.getText().isEmpty() ||
                    data.pathImage == null ) {
                // Afficher un message d'erreur si l'un des champs est vide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Veuillez remplir tous les champs.");
                alert.showAndWait();
                return; // Sortir de la méthode si un champ est vide
            }

            // Vérification si la durée est un double valide
            double duree;
            try {
                duree = Double.parseDouble(DureeCours.getText());
            } catch (NumberFormatException ex) {
                // Afficher un message d'erreur si la durée n'est pas un nombre valide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("La durée doit être un nombre valide.");
                alert.showAndWait();
                return; // Sortir de la méthode si la durée n'est pas valide
            }

            // Convertir le nom du cours en majuscules
            String nomCoursText = nomCours.getText().toUpperCase();

            // Vérifier si le nom du cours correspond à l'une des valeurs spécifiées
            String[] coursValides = {"DOS", "EPAULES", "BRAS", "POITRINE", "JAMBES", "ABDO"};
            boolean nomCoursValide = false;
            for (String cours : coursValides) {
                if (nomCoursText.equals(cours)) {
                    nomCoursValide = true;
                    break;
                }
            }
            if (!nomCoursValide) {
                // Afficher un message d'erreur si le nom du cours n'est pas valide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Le nom du cours n'est pas valide. Veuillez saisir l'un des cours suivants : DOS, EPAULES, BRAS, POITRINE, JAMBES, ABDO.");
                alert.showAndWait();
                return; // Sortir de la méthode si le nom du cours n'est pas valide
            }

            // Ajouter le cours si toutes les vérifications passent
            ps.ajouter(new Cours(
                    nomCoursText, // Utiliser le nom du cours en majuscules
                    DescriptionCours.getText(),
                    ContenuCours.getText(),
                    data.pathImage,
                    duree
            ));

            emailSender.sendEmail(mailll, "test", "Nouveau Cours", "Nous vous invite à consultez notre nouveau cours" + "test");



            // Réinitialiser les champs à une chaîne vide
            nomCours.setText("");
            DescriptionCours.setText("");
            ContenuCours.setText("");
            DureeCours.setText("");
            data.pathImage = null;
            dashviewimage.setImage(null);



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


//    public void importVbtn() {
//        FileChooser openFile = new FileChooser();
//        openFile.getExtensionFilters().add(new FileChooser.ExtensionFilter("Video files", "*.mp4", "*.avi", "*.mkv"));
//        File file = openFile.showOpenDialog(main_form.getScene().getWindow());
//        if (file != null) {
//            data.pathVideo = file.getAbsolutePath();
//            Media media = new Media(file.toURI().toString());
//            MediaPlayer mediaPlayer = new MediaPlayer(media);
//            dashviewvideo.setMediaPlayer(mediaPlayer);
//        }
//    }

    public void importIbtn() {
        FileChooser openFile = new FileChooser();
        openFile.getExtensionFilters().add(new FileChooser.ExtensionFilter("Open image file", "*png", "*jpg", "*.mp4"));
        File file = openFile.showOpenDialog(main_form.getScene().getWindow());
        if (file != null) {
            data.pathImage = file.getAbsolutePath();
            image = new Image(file.toURI().toString(), 200, 140, false, true);
            dashviewimage.setImage(image);
        }
    }


    @FXML
    void updatecours() {
        try {
            // Vérification de la saisie pour chaque champ
            if (nomCours.getText().isEmpty() || DescriptionCours.getText().isEmpty() ||
                    ContenuCours.getText().isEmpty() || DureeCours.getText().isEmpty()) {
                // Afficher un message d'erreur si l'un des champs est vide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Veuillez remplir tous les champs.");
                alert.showAndWait();
                return;
            }

            // Vérification si la durée est un double valide
            double duree;
            try {
                duree = Double.parseDouble(DureeCours.getText());
            } catch (NumberFormatException ex) {
                // Afficher un message d'erreur si la durée n'est pas un nombre valide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("La durée doit être un nombre valide.");
                alert.showAndWait();
                return; //
            }

            // Convertir le nom du cours en majuscules
            String nomCoursText = nomCours.getText().toUpperCase();

            // Vérifier si le nom du cours est l'un des six choix autorisés
            if (!nomCoursText.equals("DOS") && !nomCoursText.equals("EPAULES") &&
                    !nomCoursText.equals("BRAS") && !nomCoursText.equals("POITRINE") &&
                    !nomCoursText.equals("JAMBES") && !nomCoursText.equals("ABDO")) {
                // Afficher un message d'erreur si le nom du cours n'est pas valide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Le nom du cours doit être l'un des choix autorisés : DOS, EPAULES, BRAS, POITRINE, JAMBES, ABDO.");
                alert.showAndWait();
                return; // Sortir de la méthode si le nom du cours n'est pas valide
            }

            Cours coursToUpdate = tableCours.getSelectionModel().getSelectedItem();
            if (coursToUpdate != null) {
                coursToUpdate.setNomCours(nomCoursText); // Utiliser le nom du cours en majuscules
                coursToUpdate.setDescriptionCours(DescriptionCours.getText());
                coursToUpdate.setContenuCours(ContenuCours.getText());
                coursToUpdate.setDureeCours(duree);
                coursToUpdate.setImageCours(data.pathImage);


                ps.modifier(coursToUpdate);

                nomCours.setText("");
                DescriptionCours.setText("");
                ContenuCours.setText("");
                DureeCours.setText("");

//                dashviewvideo.setMediaPlayer(null);
                data.pathImage = null;
                dashviewimage.setImage(null);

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
    void updateR() {
        try {
            // Vérification de la saisie pour chaque champ
            if (ContenuCommentaire.getText().isEmpty()) {
                // Afficher un message d'erreur si l'un des champs est vide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Veuillez remplir tous les champs.");
                alert.showAndWait();
                return;
            }

            Review reviewToUpdate = tableCommentaire.getSelectionModel().getSelectedItem();
            if (reviewToUpdate != null) {
                reviewToUpdate.setContenuCommentaire(ContenuCommentaire.getText());
                rs.modifierReview(reviewToUpdate);

                ContenuCommentaire.setText("");


                refreshTableView2();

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
    void removecours() {
        Cours selectedcours = tableCours.getSelectionModel().getSelectedItem();
        if (selectedcours != null) {
            try {
                ps.supprimer(selectedcours.getIdCours());
                refreshTableView();
                refreshTableView2();

                nomCours.setText("");
                DescriptionCours.setText("");
                ContenuCours.setText("");
                DureeCours.setText("");
                data.pathVideo = null;
//              dashviewvideo.setMediaPlayer(null);
                data.pathImage = null;
                dashviewimage.setImage(null);

                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Success");
                successAlert.setContentText("La suppression a été effectuée avec succès.");
                successAlert.showAndWait();
            } catch (SQLException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setContentText("Veuillez sélectionner un cours à supprimer.");
            alert.showAndWait();
        }
    }

    @FXML
    void removereview() {
        Review selectedR = tableCommentaire.getSelectionModel().getSelectedItem();
        if (selectedR != null) {
            try {
                rs.supprimerReview(selectedR.getIdCommentaire());
                refreshTableView2();

                ContenuCommentaire.setText("");

                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Success");
                successAlert.setContentText("La suppression a été effectuée avec succès.");
                successAlert.showAndWait();
            } catch (SQLException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setContentText("Veuillez sélectionner un cours à supprimer.");
            alert.showAndWait();
        }
    }


    private void refreshTableView() {
        try {
            List<Cours> coursList = ps.afficher();
            ObservableList<Cours> observableList = FXCollections.observableArrayList(coursList);
            tableCours.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void refreshTableView2() {
        try {
            List<Review> reviewList = rs.afficherR();
            ObservableList<Review> observableList = FXCollections.observableArrayList(reviewList);
            tableCommentaire.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        Cours_col_id.setCellValueFactory(new PropertyValueFactory<>("idCours"));
        Cours_col_nom.setCellValueFactory(new PropertyValueFactory<>("NomCours"));
        Cours_col_description.setCellValueFactory(new PropertyValueFactory<>("DescriptionCours"));
        Cours_col_duree.setCellValueFactory(new PropertyValueFactory<>("DureeCours"));
        Cours_col_contenu.setCellValueFactory(new PropertyValueFactory<>("ContenuCours"));
        Cours_col_Like.setCellValueFactory(new PropertyValueFactory<>("aime"));
        Cours_col_Dislike.setCellValueFactory(new PropertyValueFactory<>("Dislike"));
        Commentaire_col_contenu.setCellValueFactory(new PropertyValueFactory<>("ContenuCommentaire"));
        Commentaire_col_idCommentaire.setCellValueFactory(new PropertyValueFactory<>("idCommentaire"));
        Commentaire_col_idCours.setCellValueFactory(new PropertyValueFactory<>("idCours"));

        refreshTableView();
        refreshTableView2();

        ContenuCours.setWrapText(true);
        DescriptionCours.setWrapText(true);

        try {
            Chart();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            Chart1();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Tri.setItems(FXCollections.observableArrayList("Par defaut", "Ascendant", "Descendant", "Plus de Like", "Plus de Dislike"));
        Tri.setValue("Par defaut");

    }

    @FXML
    void rowClicked() {
        Cours clickedCours = tableCours.getSelectionModel().getSelectedItem();
        if (clickedCours != null) {
            nomCours.setText(clickedCours.getNomCours());
            DescriptionCours.setText(clickedCours.getDescriptionCours());
            ContenuCours.setText(clickedCours.getContenuCours());
            DureeCours.setText(String.valueOf(clickedCours.getDureeCours()));

//            loadVideo(clickedCours.getVideoCours(), dashviewvideo);
            data.pathImage = clickedCours.getImageCours();
            loadImage(clickedCours.getImageCours(), dashviewimage);
        }
    }

    @FXML
    void rowClicked2() {
        Review clickedR = tableCommentaire.getSelectionModel().getSelectedItem();
        if (clickedR != null) {
            ContenuCommentaire.setText(clickedR.getContenuCommentaire());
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
                Image image = new Image(file.toURI().toString());
                imageView.setImage(image);
            } else {
                imageView.setImage(null);
            }
        } else {
            imageView.setImage(null);
        }
    }

    private void Chart() throws SQLException {
        barchart.getData().add(ps.chart());
    }

    private void Chart1() throws SQLException {
        barchart1.getData().add(ps.chart1());
    }

    @FXML
    private void sortCours() {
        String selectedSort = Tri.getValue();

        if (selectedSort != null && !selectedSort.isEmpty()) {
            List<Cours> cours = ps.getAll(); // Assuming sa is your service to retrieve announcements

            // Sorting logic...
            switch (selectedSort) {
                case "Ascendant":
                    sortedCours = cours.stream()
                            .sorted(Comparator.comparingDouble(models.Cours::getDureeCours))
                            .collect(Collectors.toList());
                    break;
                case "Descendant":
                    sortedCours = cours.stream()
                            .sorted(Comparator.comparingDouble(models.Cours::getDureeCours).reversed())
                            .collect(Collectors.toList());
                    break;
                case "Plus de Like":
                    sortedCours = cours.stream()
                            .sorted(Comparator.comparingInt(models.Cours::getAime).reversed())
                            .collect(Collectors.toList());
                    break;
                case "Plus de Dislike":
                    sortedCours = cours.stream()
                            .sorted(Comparator.comparingInt(models.Cours::getDislike).reversed())
                            .collect(Collectors.toList());
                    break;
            }


            if (sortedCours != null) {
                refreshUI(sortedCours);
            }
        }
    }

    private void refreshUI(List<Cours> sortedCours) {
        tableCours.getItems().clear();
        tableCours.getItems().addAll(sortedCours);
    }

    @FXML
    private void searchTextChanged() {
        String searchText = searchField.getText().toLowerCase();
        tableCours.getItems().clear();

        // Get all courses
        List<Cours> allCourses = ps.getAll();

        // Apply search filter
        List<Cours> filteredCourses = allCourses.stream()
                .filter(cours ->
                        cours.getNomCours().toLowerCase().contains(searchText))
                .collect(Collectors.toList());

        refreshUI(filteredCourses);
    }

    @FXML
    void ExportPdf() {
        CoursService se = new CoursService();
        ArrayList<Cours> arrayList = (ArrayList<Cours>) se.getAll();
        ObservableList<Cours> list = FXCollections.observableList(arrayList);
        try {
            Document document = new Document();
            // Create a PdfWriter instance with the FileOutputStream
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream("cours.pdf"));
            document.open();

            // Créer une table avec 5 colonnes
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100); // Définir la largeur de la table à 100% de la page

            // Définir la largeur de chaque colonne en pourcentage de la largeur de la table
            //float[] columnWidths = {8f, 10f, 30f, 10f, 35f}; // Exemple de largeurs pour chaque colonne
            float[] columnWidths = {8f, 10f, 30f, 10f};
            table.setWidths(columnWidths);

            // Ajouter les en-têtes de colonne
            table.addCell("ID Cours");
            table.addCell("Nom Cours");
            table.addCell("Description Cours");
            table.addCell("Duree Cours");
            // table.addCell("Contenu Cours");

            // Ajouter les données de chaque cours
            for (Cours cours : list) {
                table.addCell(String.valueOf(cours.getIdCours()));
                table.addCell(cours.getNomCours());
                table.addCell(cours.getDescriptionCours());
                table.addCell(cours.getDureeCours().toString());
                //table.addCell(cours.getContenuCours());
            }

            // Ajouter la table au document
            document.add(table);
            document.close();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("PDF");
            alert.setContentText("PDF créé avec succès !");
            alert.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}




