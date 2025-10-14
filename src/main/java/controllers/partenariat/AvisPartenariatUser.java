package controllers.partenariat;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;
import models.AvisPartenariat;
import models.Partenariat;
import models.User;
import org.controlsfx.control.Notifications;
import org.controlsfx.control.Rating;
import services.OnChangeListener;
import services.ServiceAvisPartenariat;
import services.ServicePartenariat;
import services.UserServices;
import utils.ExportExcel;
import utils.Session;


import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.List;


public class AvisPartenariatUser implements OnChangeListener {

    @FXML
    private GridPane grid;

    @FXML
    private TextArea tacomment;

    @FXML
    private Rating rate;
    ServiceAvisPartenariat serviceAvisPartenariat =new ServiceAvisPartenariat();
    ServicePartenariat servicePartenariat=new ServicePartenariat();
    @FXML
    private Label idgetter;
    @FXML
    private TextField tfrecherche;

    @FXML
    private ComboBox<String> cbtri;
    int id;

    private User u;
    @FXML
    public void initialize() throws IOException {

        UserServices userServices = new UserServices();
         u = userServices.getUserById_Account(Session.getAccount_id());//star AZIZ bech tekhedh user mel session


        refresh(servicePartenariat.afficher());
        recherche_avance();
        cbtri.getItems().setAll("Nom","Description","Date Debut","Date Fin");
    }
    @FXML
    void ajouterAvis(ActionEvent event) throws IOException {
        AvisPartenariat avisPartenariat=new AvisPartenariat();
        avisPartenariat.setIdPartenariat(id);
        avisPartenariat.setIdUser(u.getAccount_id());//idLogin
        avisPartenariat.setCommentaire(tacomment.getText());
        avisPartenariat.setNote((int)rate.getRating());
        serviceAvisPartenariat.ajouter(avisPartenariat);
        Notifications.create().title("Avis Ajoute").text("Avis Ajoute avec succes").hideAfter(Duration.seconds(5)).showInformation();


        refresh(servicePartenariat.afficher());


    }
    public void refresh(List<Partenariat> list) throws IOException {
        grid.getChildren().clear();
        if(list.size()>0){
            id=list.get(0).getId();
        }
        int column=0;
        int row=1;
        for(Partenariat p:list){
            //************************************************************
            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(getClass().getResource("/partenariat/partenariat-card-view.fxml"));
            AnchorPane onePartenariatCard = fxmlLoader.load();
            PartenariatCardView partenariatCardController = fxmlLoader.getController();
            partenariatCardController.remplireData(p);
            //**************************************************************

            if(column==2){
                column=0;
                row++;
            }
            grid.add(onePartenariatCard,column++,row);
            GridPane.setMargin(onePartenariatCard,new Insets(10));

        }
    }

    @Override
    public void onSupprimerClicked() {

    }

    @Override
    public void onModifierClicked(Partenariat p) {

    }

    @Override
    public void onCardClick(int idPartenariat) {
        id=idPartenariat;
        idgetter.setText(String.valueOf(id));
    }
    @FXML
    void gotoPartenariat(ActionEvent event) throws IOException {
     /*   FXMLLoader fxmlLoader = new FXMLLoader(FXMain.class.getResource("gestion-partenariat-admin.fxml"));
        Parent root= null;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Window current=idgetter.getScene().getWindow();
        ((Stage)current).close();
        Stage stage=new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("MR BEAST");
        stage.show(); */

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/partenariat/gestion-partenariat-admin.fxml"));
        Parent root = loader.load();

        Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#content_area");

        // Vider la pane et afficher le contenu de
        contentArea.getChildren().clear();
        contentArea.getChildren().add(root);
    }
    @FXML
    void abonner(ActionEvent event) throws IOException {
        String filename="Abonnement.xlsx";
        File file=new File("C:\\Users\\MSI\\Desktop\\borhen"+filename);
        ExportExcel.exportToExcel(file);
        if(file.exists()){
            if(Desktop.isDesktopSupported()){
                Desktop.getDesktop().open(file);
            }
        }
    }
    void recherche_avance() throws IOException {
        refresh(servicePartenariat.afficher());
        ObservableList<Partenariat> data= FXCollections.observableArrayList(servicePartenariat.afficher());
        FilteredList<Partenariat> filteredList=new FilteredList<>(data, p->true);
        tfrecherche.textProperty().addListener(((observableValue, oldValue, newValue) -> {
            filteredList.setPredicate(p->{
                if(newValue.isEmpty()||newValue==null){
                    return true;
                }
                else if(p.getNom().toLowerCase().contains(newValue.toLowerCase())){
                    return true;
                }
                else if(p.getDescription().toLowerCase().contains(newValue.toLowerCase())){
                    return true;
                }
                else if(String.valueOf(p.getDateDebut()).contains(newValue)){
                    return true;
                }
                else if(String.valueOf(p.getDateFin()).contains(newValue)){
                    return true;
                }
                else{
                    return false;
                }
            });
            try {
                refresh(filteredList);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }));
    }
    @FXML
    void tri(ActionEvent event) throws IOException {
        refresh(servicePartenariat.triParCritere(cbtri.getValue()));
    }
}
