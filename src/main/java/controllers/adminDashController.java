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

public class adminDashController implements Initializable {

    @FXML
    private Pane content_area;
    @FXML
    private HBox usersBtn;
    @FXML
    private HBox coursesBtn;

    @FXML
    private HBox productsBtn;
    @FXML
    private HBox commandsBtn;

    @FXML
    private HBox partnersBtn;


    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Parent root = null;
        try {


            Parent fxml = FXMLLoader.load(getClass().getResource("/crud.fxml"));
            content_area.getChildren().removeAll();
            content_area.getChildren().setAll(fxml);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    @FXML
    private void open_usersList(MouseEvent event) throws IOException {
        Parent fxml = FXMLLoader.load(getClass().getResource("/crud.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!usersBtn.getStyleClass().contains("activeLink")) {
            usersBtn.getStyleClass().add("activeLink");

            if (coursesBtn.getStyleClass().contains("activeLink")) {
                coursesBtn.getStyleClass().remove("activeLink");

            } else if (productsBtn.getStyleClass().contains("activeLink")) {
                productsBtn.getStyleClass().remove("activeLink");

            }
            else if (commandsBtn.getStyleClass().contains("activeLink")) {
                commandsBtn.getStyleClass().remove("activeLink");

            }
            else if (partnersBtn.getStyleClass().contains("activeLink")) {
                partnersBtn.getStyleClass().remove("activeLink");

            }

        }
    }

    @FXML
    void open_coursesList(MouseEvent event) throws IOException{
        Parent fxml = FXMLLoader.load(getClass().getResource("/courses/dashboard1.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!coursesBtn.getStyleClass().contains("activeLink")) {
            coursesBtn.getStyleClass().add("activeLink");

            if (usersBtn.getStyleClass().contains("activeLink")) {
                usersBtn.getStyleClass().remove("activeLink");

            } else if (productsBtn.getStyleClass().contains("activeLink")) {
                productsBtn.getStyleClass().remove("activeLink");

            }
            else if (commandsBtn.getStyleClass().contains("activeLink")) {
                commandsBtn.getStyleClass().remove("activeLink");

            }
            else if (partnersBtn.getStyleClass().contains("activeLink")) {
                partnersBtn.getStyleClass().remove("activeLink");

            }

        }

    }

    @FXML
    void open_commandsList(MouseEvent event) throws IOException {
        Parent fxml = FXMLLoader.load(getClass().getResource("/chedly/admin.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!commandsBtn.getStyleClass().contains("activeLink")) {
            commandsBtn.getStyleClass().add("activeLink");

            if (usersBtn.getStyleClass().contains("activeLink")) {
                usersBtn.getStyleClass().remove("activeLink");

            } else if (productsBtn.getStyleClass().contains("activeLink")) {
                productsBtn.getStyleClass().remove("activeLink");

            }
            else if (coursesBtn.getStyleClass().contains("activeLink")) {
                coursesBtn.getStyleClass().remove("activeLink");

            }
            else if (partnersBtn.getStyleClass().contains("activeLink")) {
                partnersBtn.getStyleClass().remove("activeLink");

            }

        }

    }

    @FXML
    void open_productList(MouseEvent event) throws IOException {
        Parent fxml = FXMLLoader.load(getClass().getResource("/produits/produit.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!productsBtn.getStyleClass().contains("activeLink")) {
            productsBtn.getStyleClass().add("activeLink");

            if (usersBtn.getStyleClass().contains("activeLink")) {
                usersBtn.getStyleClass().remove("activeLink");

            } else if (commandsBtn.getStyleClass().contains("activeLink")) {
                commandsBtn.getStyleClass().remove("activeLink");

            }
            else if (coursesBtn.getStyleClass().contains("activeLink")) {
                coursesBtn.getStyleClass().remove("activeLink");

            }
            else if (partnersBtn.getStyleClass().contains("activeLink")) {
                partnersBtn.getStyleClass().remove("activeLink");

            }

        }

    }

    @FXML
    void open_partenariatList(MouseEvent event) throws IOException {
        Parent fxml = FXMLLoader.load(getClass().getResource("/partenariat/gestion-partenariat-admin.fxml"));
        content_area.getChildren().removeAll();
        content_area.getChildren().setAll(fxml);

        // set active class
        if (!partnersBtn.getStyleClass().contains("activeLink")) {
            partnersBtn.getStyleClass().add("activeLink");

            if (usersBtn.getStyleClass().contains("activeLink")) {
                usersBtn.getStyleClass().remove("activeLink");

            } else if (commandsBtn.getStyleClass().contains("activeLink")) {
                commandsBtn.getStyleClass().remove("activeLink");

            }
            else if (coursesBtn.getStyleClass().contains("activeLink")) {
                coursesBtn.getStyleClass().remove("activeLink");

            }
            else if (productsBtn.getStyleClass().contains("activeLink")) {
                productsBtn.getStyleClass().remove("activeLink");

            }

        }

    }




}
