package controllers.produits;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import models.Produit;
import utils.MyDataBase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductsPageController {

    @FXML
    private ListView<Produit> produitListView;

    private String nomc;
    private Connection connection;

    public void setNomc(String nomc) {
        this.nomc = nomc;
        this.connection = MyDataBase.getInstance().getconn();
        loadProductsForCategory();
    }

    private void loadProductsForCategory() {
        try {
            // Retrieve products belonging to the selected category
            List<Produit> produit = getProductsByCategory(nomc);

            // Populate the ListView with products
            produitListView.getItems().clear();
            produitListView.getItems().addAll(produit);
            produitListView.setCellFactory(param -> new ProductCell());
        } catch (SQLException e) {
            e.printStackTrace();
            // Handle SQL exception
        }
    }

    // Retrieve products belonging to the specified category
    private List<Produit> getProductsByCategory(String nomc) throws SQLException {
        List<Produit> produits = new ArrayList<>();
        String query = "SELECT * FROM produit WHERE nomc = ?";
        PreparedStatement statement = connection.prepareStatement(query);
        statement.setString(1, nomc);
        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
            // Retrieve product details from the result set
            int id_produit = resultSet.getInt("id_produit");
            String nomp = resultSet.getString("nomp");
            String descriptionp = resultSet.getString("descriptionp");
            double prixp = resultSet.getDouble("prixp");
            int stockp = resultSet.getInt("stockp");
            String imagep = resultSet.getString("imagep");
            // Create a Produit object and add it to the list
            Produit produit = new Produit(id_produit, nomp, descriptionp, prixp, stockp, imagep, nomc);
            produit.setPromotion(resultSet.getInt("promotion"));
            produits.add(produit);
        }
        return produits;
    }

    // Custom ListCell to display product details
    // Custom ListCell to display product details
    // Custom ListCell to display product details
    private class ProductCell extends ListCell<Produit> {
        @Override
        protected void updateItem(Produit produit, boolean empty) {
            super.updateItem(produit, empty);

            if (produit == null || empty) {
                setText(null);
                setGraphic(null);
            } else {
                // Create an HBox to hold the product details
                HBox hbox = new HBox(10);

                // Load the product image
                Image image = new Image("file:///" + produit.getImagep());
                ImageView imageView = new ImageView(image);
                // Set dimensions or other properties for the ImageView
                imageView.setFitWidth(100);
                imageView.setFitHeight(100);

                // Add the ImageView to the HBox
                hbox.getChildren().add(imageView);

                // Add other product details to the HBox
                Label nameLabel = new Label("Name: ");
                nameLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red;");
                Label nameValueLabel = new Label(produit.getNomp());
                Label descriptionLabel = new Label("Description: ");
                descriptionLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red;");
                Label descriptionValueLabel = new Label(produit.getDescriptionp());
                Label priceLabel = new Label("Price: ");
                priceLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red;");
                Label priceValueLabel = new Label("$" + produit.getPrixp());
                Label stockLabel = new Label("Stock: ");
                stockLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red;");
                Label stockValueLabel = new Label(String.valueOf(produit.getStockp()));

                stockLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: red;");
                System.out.println("Produit prix"+produit.getPromotion());
                if (produit.getPromotion() !=0){

                    double amount = 0 ;
                    amount =produit.getPrixp()-((produit.getPrixp()*produit.getPromotion())/100);

                    Label promotionLabel = new Label("Promtion");
                    Label promotionValueLabel = new Label("$"+String.valueOf(amount));

                    hbox.getChildren().addAll(nameLabel, nameValueLabel, descriptionLabel, descriptionValueLabel, priceLabel, priceValueLabel, stockLabel, stockValueLabel,promotionLabel,promotionValueLabel);
                }
                else {

                    hbox.getChildren().addAll(nameLabel, nameValueLabel, descriptionLabel, descriptionValueLabel, priceLabel, priceValueLabel, stockLabel, stockValueLabel);
                }
                setGraphic(hbox);
            }
        }
    }


}
