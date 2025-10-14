package controllers.partenariat;

import javafx.application.HostServices;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import models.Partenariat;
import org.controlsfx.control.Rating;
import services.OnChangeListener;
import services.ServiceAvisPartenariat;
import services.ServicePartenariat;

import java.io.File;

public class PartenariatCardView {

    @FXML
    private ImageView img;

    @FXML
    private Label lnom;

    @FXML
    private Label ldatedebut;

    @FXML
    private Label ldatefin;

    @FXML
    private Label ldesc;
    @FXML
    private Rating rate;
    @FXML
    private ImageView btnsupp;

    @FXML
    private ImageView btnicon;
    Partenariat p;
    private HostServices hostServices;
    private OnChangeListener onChangeListener;
    @FXML
    public void initialize() {
        rate.setDisable(true);
    }

    public void setOnChangeListener(OnChangeListener onChangeListener) {
        this.onChangeListener = onChangeListener;
    }

    public void setHostServices(HostServices hostServices){
        this.hostServices=hostServices;
    }
    ServicePartenariat servicePartenariat=new ServicePartenariat();
    ServiceAvisPartenariat serviceAvisPartenariat=new ServiceAvisPartenariat();
    public void remplireData(Partenariat p){
        this.p=p;
        rate.setRating(serviceAvisPartenariat.getAvisPartenariat(p.getId()));
        lnom.setText(p.getNom());
        ldesc.setText(p.getDescription());
        ldatedebut.setText(String.valueOf(p.getDateDebut()));
        ldatefin.setText(String.valueOf(p.getDateFin()));
        File file=new File("C:\\Users\\MSI\\Desktop\\Gestion_User2\\Gestion_User2\\src\\main\\resources\\partenariat\\"+p.getImage());
        Image image=new Image(file.toURI().toString());
        img.setImage(image);

    }
    public void userdisableicon(){
        btnicon.setVisible(false);
        btnsupp.setVisible(false);
        btnicon.setDisable(true);
        btnsupp.setDisable(true);

    }

    @FXML
    void gotoFacebookPage(MouseEvent event) {
        if(hostServices!=null && p!=null){
            hostServices.showDocument(p.getFacebookURL());
        }
    }

    @FXML
    void gotoInstagramPage(MouseEvent event) {
        if(hostServices!=null && p!=null){
            hostServices.showDocument(p.getInstagramURL());
        }
    }
    @FXML
    void supprimerPartenariat(MouseEvent event) {
        servicePartenariat.supprimer(p.getId());
        if(onChangeListener!=null){
            onChangeListener.onSupprimerClicked();
        }
    }
    @FXML
    void modifierPartenariat(MouseEvent event) {
      //  if(onChangeListener!=null){
            System.out.println(p);
           // onChangeListener.onModifierClicked(p);
        TextField tfnom = (TextField  ) ((Node) event.getSource()).getScene().lookup("#tfnom");
        tfnom.setText(p.getNom());
Partenariat.setIdpart(p.getId());
        }

    @FXML
    void selectCard(MouseEvent event) {
        if(onChangeListener!=null){
            onChangeListener.onCardClick(p.getId());
        }
    }

}
