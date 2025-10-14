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
import models.Command;
import models.Panier;
import services.ServiceCommand;

import java.net.URL;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class adminController implements Initializable {
    ServiceCommand sc = new ServiceCommand();

    @FXML
    private TextField searchField;

    @FXML
    private TableColumn<Command, String> searchResultC;


    @FXML
    private TextField comDate;

    @FXML
    private TableColumn<Command, Double> costC;

    @FXML
    private TableColumn<Command, String> dateC;

    @FXML
    private TableColumn<Command, String> etatC;

    @FXML
    private TextField etatCommande;

    @FXML
    private TableColumn<Command, Integer> idC;

    @FXML
    private TableColumn<Command, Integer> idCC;

    @FXML
    private TableColumn<Command, String> livC;

    @FXML
    private TextField livMethod;

    @FXML
    private TableColumn<Command, String> payC;

    @FXML
    private TextField payMethod;

    @FXML
    private TextField totalCost;



    @FXML
    private TableView<Command> tableC;


    private void refreshTableView() {
        try {
            List<Command> userList = sc.afficherCommands();
            ObservableList<Command> observableList = FXCollections.observableArrayList(userList);
            tableC.setItems(observableList);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override

    public void initialize(URL url, ResourceBundle resourceBundle) {
      // idCC.setCellValueFactory(new PropertyValueFactory<>("id_commande"));
        // idC.setCellValueFactory(new PropertyValueFactory<>("id"));
        dateC.setCellValueFactory(new PropertyValueFactory<>("comDate"));
        costC.setCellValueFactory(new PropertyValueFactory<>("totalCost"));
        payC.setCellValueFactory(new PropertyValueFactory<>("payMethod"));
        livC.setCellValueFactory(new PropertyValueFactory<>("livMethod"));
        etatC.setCellValueFactory(new PropertyValueFactory<>("etatCommande"));

        searchResultC.setCellValueFactory(new PropertyValueFactory<>("comDate"));
        refreshTableView();


        refreshTableView();
    }

    @FXML
    public void supprimer(javafx.event.ActionEvent actionEvent) {
        Command selectedUser = tableC.getSelectionModel().getSelectedItem();
        if (selectedUser != null) {
            try {
                sc.supprimer(selectedUser.getId_command());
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
        Command clickedUser = tableC.getSelectionModel().getSelectedItem();
        if (clickedUser != null) {

            comDate.setText(clickedUser.getComDate());
            totalCost.setText(String.valueOf(clickedUser.getTotalCost()));
            payMethod.setText(String.valueOf(clickedUser.getPayMethod()));
            livMethod.setText(String.valueOf(clickedUser.getLivMethod()));
            etatCommande.setText(String.valueOf(clickedUser.getEtatCommande()));



        }
    }

    @FXML
    void updateCommand(javafx.event.ActionEvent actionEvent) {
        try {
            // Vérification de la saisie pour chaque champ
            if (comDate.getText().isEmpty() || totalCost.getText().isEmpty() ||
                    payMethod.getText().isEmpty() || livMethod.getText().isEmpty() ||
                    etatCommande.getText().isEmpty() ) {
                // Afficher un message d'erreur si l'un des champs est vide
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setContentText("Veuillez remplir tous les champs.");
                alert.showAndWait();
                return;
            }



            Command commandToUpdate = tableC.getSelectionModel().getSelectedItem();
            if (commandToUpdate != null) {
                commandToUpdate.setComDate(comDate.getText());
                commandToUpdate.setTotalCost(Float.parseFloat(totalCost.getText()));
                commandToUpdate.setPayMethod(payMethod.getText());
                commandToUpdate.setLivMethod(livMethod.getText());
                commandToUpdate.setEtatCommande(etatCommande.getText());


                sc.modifierCommand(commandToUpdate);

                // Effacer les champs après la mise à jour
                comDate.setText("");
                totalCost.setText("");
                payMethod.setText("");
                livMethod.setText("");
                etatCommande.setText("");


                refreshTableView(); // Mettez à jour la table après modification

                // Afficher une alerte de succès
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
    void chercher(javafx.event.ActionEvent actionEvent) {
        try {
            String keyword = searchField.getText().trim();
            if (!keyword.isEmpty()) {
                List<Command> searchResults = sc.chercherCommands(keyword);
                ObservableList<Command> observableList = FXCollections.observableArrayList(searchResults);
                tableC.setItems(observableList);
            } else {
                // Si le champ de recherche est vide, afficher toutes les commandes
                refreshTableView();
            }
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

}
