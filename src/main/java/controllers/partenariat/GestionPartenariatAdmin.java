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
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.util.Duration;
import models.Partenariat;
import models.User;
import org.controlsfx.control.Notifications;
import services.OnChangeListener;
import services.ServicePartenariat;
import services.UserServices;
import utils.Session;

import java.io.File;
import java.io.IOException;
import java.sql.Date;
import java.time.Instant;
import java.time.ZoneId;
import java.util.List;

public class GestionPartenariatAdmin   {

    @FXML
    private TextField tfnom;

    @FXML
    private TextField tfimage;

    @FXML
    private DatePicker dpdebut;

    @FXML
    private DatePicker dpfin;

    @FXML
    private TextField tffb;

    @FXML
    private TextField tfig;

    @FXML
    private TextArea tadesc;
    @FXML
    private AnchorPane anchore;

    @FXML
    private GridPane grid;
    @FXML
    private ImageView selectedImg;
    @FXML
    private TextField tfrecherche;

    @FXML
    private ComboBox<String> cbtri;

    @FXML
    private Button gotoAvisBtn;
    ServicePartenariat servicePartenariat=new ServicePartenariat();
    int idModifier;
    @FXML
    public void initialize() throws IOException {
     UserServices   userServices = new UserServices();
     //  User u = userServices.getUserById_Account(Session.getAccount_id());//star AZIZ bech tekhedh user mel session
        if ("admin".equals(userServices.getUserRole(Session.getAccount_id()))) {
            gotoAvisBtn.setVisible(false);
        }

        tfimage.setDisable(true);
        refresh(servicePartenariat.afficher());
        recherche_avance();
        cbtri.getItems().setAll("Nom","Description","Date Debut","Date Fin");
    }
    public String controleDeSaisie(){
        String erreur="";
        if(tfnom.getText().isEmpty()){
            erreur+="-Nom vide!\n";
        }
        if(tfig.getText().isEmpty()){
            erreur+="-Instagram URL vide!\n";
        }
        if(tffb.getText().isEmpty()){
            erreur+="-Facebook URL vide!\n";
        }
        if(tfimage.getText().isEmpty()){
            erreur+="-Image vide!\n";
        }
        if(tadesc.getText().isEmpty()){
            erreur+="-Description vide!\n";
        }
        if(dpdebut.getValue()==null){
            erreur+="-Date debut vide!\n";
        }
        if(dpfin.getValue()==null){
            erreur+="-Date fin vide!\n";
        }
        if(dpdebut.getValue()!=null && dpfin.getValue()!=null){
            if(dpdebut.getValue().isAfter(dpfin.getValue())){
                erreur+="-Date debut doit etre avant date fin!\n";
            }
        }
        return erreur;
    }

    @FXML
    void ajouterPartenariat(ActionEvent event) throws IOException {
        if(controleDeSaisie().length()>0){
            Alert alert=new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Formulaire invalide");
            alert.setContentText(controleDeSaisie());
            alert.showAndWait();
        }
        else{
            Partenariat p=new Partenariat();
            p.setNom(tfnom.getText());
            p.setImage(tfimage.getText());
            p.setFacebookURL(tffb.getText());
            p.setInstagramURL(tfig.getText());
            p.setDescription(tadesc.getText());
            p.setDateDebut(Date.valueOf(dpdebut.getValue()));
            p.setDateFin(Date.valueOf(dpfin.getValue()));
            servicePartenariat.ajouter(p);
            Notifications.create().title("Ajouter Partenariat").text("Ajout avec succes").hideAfter(Duration.seconds(5)).showInformation();
            refresh(servicePartenariat.afficher());
        }


    }
    @FXML
    void modifierPartenariat(ActionEvent event) throws IOException {
        if(controleDeSaisie().length()>0){
            Alert alert=new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Formulaire invalide");
            alert.setContentText(controleDeSaisie());
            alert.showAndWait();
        }
        else{
            Partenariat p=new Partenariat();
            p.setId(Partenariat.getIdpart());
            p.setNom(tfnom.getText());
            p.setImage(tfimage.getText());
            p.setFacebookURL(tffb.getText());
            p.setInstagramURL(tfig.getText());
            p.setDescription(tadesc.getText());
            p.setDateDebut(Date.valueOf(dpdebut.getValue()));
            p.setDateFin(Date.valueOf(dpfin.getValue()));
                servicePartenariat.modifier(p);
            Notifications.create().title("Modification Partenariat").text("Modif avec succes").hideAfter(Duration.seconds(5)).showInformation();

            refresh(servicePartenariat.afficher());
        }

    }

    @FXML
    void uploadImage(ActionEvent event) {
        FileChooser open=new FileChooser();
        Stage stage=(Stage) anchore.getScene().getWindow();
        File file=open.showOpenDialog(stage);
        if(file!=null){
            String filename=file.getName();
            tfimage.setText(filename);
            Image img=new Image(file.toURI().toString());
            selectedImg.setImage(img);

        }
    }
    public void refresh(List<Partenariat> list) throws IOException {
        grid.getChildren().clear();
        int column=0;
        int row=1;
        for(Partenariat p:list){

            /*FXMLLoader card = new FXMLLoader(FXMain.class.getResource("partenariat-card-view.fxml"));
            AnchorPane anchorPane= null;
            try {
                anchorPane = card.load();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            PartenariatCardView controller=card.getController();

            controller.remplireData(p);
            controller.setOnChangeListener(this);
            controller.setHostServices(FXMain.getHostServicesInstance());

             */

            FXMLLoader fxmlLoader = new FXMLLoader();
            fxmlLoader.setLocation(getClass().getResource("/partenariat/partenariat-card-view.fxml"));
            AnchorPane onePartenariatCard = fxmlLoader.load();
            PartenariatCardView partenariatCardController = fxmlLoader.getController();
            partenariatCardController.remplireData(p);

            if(column==2){
                column=0;
                row++;
            }
            grid.add(onePartenariatCard,column++,row);
            GridPane.setMargin(onePartenariatCard,new Insets(10));

        }
    }








    @FXML
    void supprimerPartenariat(MouseEvent event) {
            try {
                grid.getChildren().clear();
                Parent fxml = FXMLLoader.load(getClass().getResource("/partenariat/gestion-partenariat-admin.fxml"));
                Pane content_area = (Pane ) ((Node) event.getSource()).getScene().lookup("#midlast");

                content_area.getChildren().removeAll();
                content_area.getChildren().setAll(fxml);

                //   refresh(servicePartenariat.afficher());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }




    public void onModifierClicked(Partenariat p) {
        idModifier=p.getId();
        tfimage.setText(p.getImage());
        tffb.setText(p.getFacebookURL());
        tfig.setText(p.getInstagramURL());
        tfnom.setText(p.getNom());
        tadesc.setText(p.getDescription());

        dpdebut.setValue(Instant.ofEpochMilli(p.getDateDebut().getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDate());
        dpfin.setValue(Instant.ofEpochMilli(p.getDateFin().getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDate());
    }

    public void onCardClick(int idPartenariat) {

    }
    @FXML
    void gotoAvis(ActionEvent event) throws IOException {
    /*    FXMLLoader fxmlLoader = new FXMLLoader(FXMain.class.getResource("avis-partenariat-user.fxml"));
        Parent root= null;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Window current=tffb.getScene().getWindow();
        ((Stage)current).close();
        Stage stage=new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("MR BEAST");
        stage.show(); */

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/partenariat/avis-partenariat-user.fxml"));
        Parent root = loader.load();

        Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#content_area");

        // Vider la pane et afficher le contenu de
        contentArea.getChildren().clear();
        contentArea.getChildren().add(root);
    }
    @FXML
    void tri(ActionEvent event) throws IOException {
        refresh(servicePartenariat.triParCritere(cbtri.getValue()));
    }
    void recherche_avance() throws IOException {
        refresh(servicePartenariat.afficher());
        ObservableList<Partenariat> data= FXCollections.observableArrayList(servicePartenariat.afficher());
        FilteredList<Partenariat> filteredList=new FilteredList<>(data,p->true);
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
    void gotoStat(ActionEvent event) throws IOException {
 /*       FXMLLoader fxmlLoader = new FXMLLoader(FXMain.class.getResource("partenariat-stat-view.fxml"));
        Parent root= null;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Window current=tffb.getScene().getWindow();
        ((Stage)current).close();
        Stage stage=new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("MR BEAST");
        stage.show();  */

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/partenariat/partenariat-stat-view.fxml"));
        Parent root = loader.load();

        Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#content_area");

        // Vider la pane et afficher le contenu de
        contentArea.getChildren().clear();
        contentArea.getChildren().add(root);
    }
    @FXML
    void gotoAvisAdmin(ActionEvent event) throws IOException {
   /*     FXMLLoader fxmlLoader = new FXMLLoader(FXMain.class.getResource("afficher-avis-admin.fxml"));
        Parent root= null;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Window current=tffb.getScene().getWindow();
        ((Stage)current).close();
        Stage stage=new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("MR BEAST");
        stage.show(); */

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/partenariat/afficher-avis-admin.fxml"));
        Parent root = loader.load();

        Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#content_area");

        // Vider la pane et afficher le contenu de
        contentArea.getChildren().clear();
        contentArea.getChildren().add(root);
    }
}
