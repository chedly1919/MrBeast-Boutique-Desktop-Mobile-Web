package controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import tests.TestFX;


import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class userDashController implements Initializable{

    @FXML
    private Pane content_area;
    @FXML
    private HBox compteBtn;
    @FXML
    private HBox coursBtn;

    @FXML
    private HBox produitsBtn;
    @FXML
    private HBox panierBtn;

    @FXML
    private HBox partenariatBtn;


    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Parent root = null;
        try {
            Parent fxml = FXMLLoader.load(getClass().getResource("/clientInterface.fxml"));
            content_area.getChildren().removeAll();
            content_area.getChildren().setAll(fxml);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    @FXML
    private void open_compte(MouseEvent event) throws IOException {
        Parent fxml = FXMLLoader.load(getClass().getResource("/clientInterface.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!compteBtn.getStyleClass().contains("activeLink")) {
            compteBtn.getStyleClass().add("activeLink");

            if (coursBtn.getStyleClass().contains("activeLink")) {
                coursBtn.getStyleClass().remove("activeLink");

            } else if (produitsBtn.getStyleClass().contains("activeLink")) {
                produitsBtn.getStyleClass().remove("activeLink");

            }
            else if (partenariatBtn.getStyleClass().contains("activeLink")) {
                partenariatBtn.getStyleClass().remove("activeLink");

            }
            else if (panierBtn.getStyleClass().contains("activeLink")) {
                panierBtn.getStyleClass().remove("activeLink");

            }


        }
    }

    @FXML
    void open_cours(MouseEvent event) throws IOException{
        Parent fxml = FXMLLoader.load(getClass().getResource("/courses/user.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!coursBtn.getStyleClass().contains("activeLink")) {
            coursBtn.getStyleClass().add("activeLink");

            if (compteBtn.getStyleClass().contains("activeLink")) {
                compteBtn.getStyleClass().remove("activeLink");

            } else if (produitsBtn.getStyleClass().contains("activeLink")) {
                produitsBtn.getStyleClass().remove("activeLink");

            }
            else if (partenariatBtn.getStyleClass().contains("activeLink")) {
                partenariatBtn.getStyleClass().remove("activeLink");

            }
            else if (panierBtn.getStyleClass().contains("activeLink")) {
                panierBtn.getStyleClass().remove("activeLink");

            }


        }

    }

    @FXML
    void open_panier(MouseEvent event) throws IOException {
        Parent fxml = FXMLLoader.load(getClass().getResource("/chedly/Panier.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!panierBtn.getStyleClass().contains("activeLink")) {
            panierBtn.getStyleClass().add("activeLink");

            if (compteBtn.getStyleClass().contains("activeLink")) {
                compteBtn.getStyleClass().remove("activeLink");

            } else if (produitsBtn.getStyleClass().contains("activeLink")) {
                produitsBtn.getStyleClass().remove("activeLink");

            }
            else if (partenariatBtn.getStyleClass().contains("activeLink")) {
                partenariatBtn.getStyleClass().remove("activeLink");

            }
            else if (coursBtn.getStyleClass().contains("activeLink")) {
                coursBtn.getStyleClass().remove("activeLink");

            }


        }

    }

    @FXML
    void open_partenariat(MouseEvent event) throws IOException{
        Parent fxml = FXMLLoader.load(getClass().getResource("/partenariat/avis-partenariat-user.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!partenariatBtn.getStyleClass().contains("activeLink")) {
            partenariatBtn.getStyleClass().add("activeLink");

            if (compteBtn.getStyleClass().contains("activeLink")) {
                compteBtn.getStyleClass().remove("activeLink");

            } else if (produitsBtn.getStyleClass().contains("activeLink")) {
                produitsBtn.getStyleClass().remove("activeLink");

            }
            else if (panierBtn.getStyleClass().contains("activeLink")) {
                panierBtn.getStyleClass().remove("activeLink");

            }
            else if (coursBtn.getStyleClass().contains("activeLink")) {
                coursBtn.getStyleClass().remove("activeLink");

            }


        }

    }

    @FXML
    void open_produits(MouseEvent event) throws IOException{
        Parent fxml = FXMLLoader.load(getClass().getResource("/chedly/ListerProduit.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!produitsBtn.getStyleClass().contains("activeLink")) {
            produitsBtn.getStyleClass().add("activeLink");

            if (compteBtn.getStyleClass().contains("activeLink")) {
                compteBtn.getStyleClass().remove("activeLink");

            } else if (partenariatBtn.getStyleClass().contains("activeLink")) {
                partenariatBtn.getStyleClass().remove("activeLink");

            }
            else if (panierBtn.getStyleClass().contains("activeLink")) {
                panierBtn.getStyleClass().remove("activeLink");

            }
            else if (coursBtn.getStyleClass().contains("activeLink")) {
                coursBtn.getStyleClass().remove("activeLink");

            }


        }

    }
}
