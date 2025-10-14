package controllers.produits;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import services.ProduitService;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class Statistique implements Initializable {



    @FXML
    private CategoryAxis Xsujet;

    @FXML
    private BarChart<String, Number> barChart;

    @FXML
    private NumberAxis yNombre;


    ProduitService produitService = new ProduitService();

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        try {
            System.out.println("ssssss");
            setDataToBarChart();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }


    private void setDataToBarChart() throws SQLException {


        // Créer le graphique à barres

        // Créer les données à afficher dans le graphique à barres
        ObservableList<XYChart.Data<String, Number>> data = FXCollections.observableArrayList();
        try {
            data.add(new XYChart.Data<>("Equipments", produitService.getNombreCatParProduct("Equipments")));
            data.add(new XYChart.Data<>("Men", produitService.getNombreCatParProduct("Men")));
            data.add(new XYChart.Data<>("Supplements", produitService.getNombreCatParProduct("Supplements")));
            data.add(new XYChart.Data<>("Woman", produitService.getNombreCatParProduct("Woman")));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        // Créer la série de données à partir des données
        XYChart.Series<String, Number> series = new XYChart.Series<>(data);
        series.setName("User Status");

        // Ajouter la série de données au graphique à barres
        barChart.getData().add(series);
    }
}
