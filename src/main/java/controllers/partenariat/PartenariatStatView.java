package controllers.partenariat;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.stage.Window;
import utils.MyDataBase;


import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PartenariatStatView
{
    @FXML
    private PieChart piechart;
    @FXML
    void retour(ActionEvent event) throws IOException {
     /*   FXMLLoader fxmlLoader = new FXMLLoader(FXMain.class.getResource("gestion-partenariat-admin.fxml"));
        Parent root= null;
        try {
            root = fxmlLoader.load();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        Window current=piechart.getScene().getWindow();
        ((Stage)current).close();
        Stage stage=new Stage();
        stage.setScene(new Scene(root));
        stage.setTitle("MR BEAST");
        stage.show();

      */

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/partenariat/gestion-partenariat-admin.fxml"));
        Parent root = loader.load();

        Pane contentArea = (Pane) ((Node) event.getSource()).getScene().lookup("#content_area");

        // Vider la pane et afficher le contenu de
        contentArea.getChildren().clear();
        contentArea.getChildren().add(root);
    }

    @FXML
    public void initialize() {
        try {
            stat();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    ObservableList<PieChart.Data> data= FXCollections.observableArrayList();
    void stat() throws SQLException {
        String query="SELECT p.id,p.nom,COUNT(a.id) as nombreAvis,AVG(a.note) AS noteMoyenne FROM partenariat p LEFT JOIN avispartenariat a ON p.id=a.id_partenariat_id GROUP BY p.id,p.nom;";
        Statement st= MyDataBase.getInstance().getconn().createStatement();
        ResultSet rs=st.executeQuery(query);
        while(rs.next()){
            String label=rs.getString("nom")+" ("+rs.getInt("nombreAvis")+ " avis, Note moyenne: "+rs.getDouble("noteMoyenne")+")";

            data.add(new PieChart.Data(label,rs.getInt("nombreAvis")));
        }
        piechart.setData(data);
    }

}