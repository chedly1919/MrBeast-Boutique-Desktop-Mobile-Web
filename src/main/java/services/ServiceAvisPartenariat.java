package services;


import models.AvisPartenariat;
import utils.FilterBadWord;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ServiceAvisPartenariat {
    Connection cnx;

    public ServiceAvisPartenariat() {
        cnx = MyDataBase.getInstance().getconn();
    }

    public void ajouter(AvisPartenariat avis) {
        try {
            String query = "INSERT INTO `avisPartenariat` (`id_user`, `commentaire`, `note`, `id_partenariat_id`) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = cnx.prepareStatement(query);
            pst.setInt(1, avis.getIdUser());
            pst.setString(2, FilterBadWord.filter(avis.getCommentaire()));
            pst.setInt(3, avis.getNote());
            pst.setInt(4, avis.getIdPartenariat());
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void modifier(AvisPartenariat avis) {
        try {
            String query = "UPDATE `avisPartenariat` SET `idUser`=?, `commentaire`=?, `note`=?, `idPartenariat`=? WHERE id=?";
            PreparedStatement pst = cnx.prepareStatement(query);
            pst.setInt(1, avis.getIdUser());
            pst.setString(2, FilterBadWord.filter(avis.getCommentaire()));
            pst.setInt(3, avis.getNote());
            pst.setInt(4, avis.getIdPartenariat());
            pst.setInt(5, avis.getId());
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void supprimer(int id) {
        try {
            String query = "DELETE FROM `avisPartenariat` WHERE id=?";
            PreparedStatement pst = cnx.prepareStatement(query);
            pst.setInt(1, id);
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<AvisPartenariat> afficher() {
        List<AvisPartenariat> la = new ArrayList<>();
        try {
            String query = "SELECT * FROM `avisPartenariat`";
            Statement st = cnx.createStatement();
            ResultSet rs = st.executeQuery(query);
            while (rs.next()) {
                AvisPartenariat a = new AvisPartenariat();
                a.setId(rs.getInt("id"));
                a.setIdUser(rs.getInt("id_user"));
                a.setCommentaire(rs.getString("commentaire"));
                a.setNote(rs.getInt("note"));
                a.setIdPartenariat(rs.getInt("id_partenariat_id"));
                la.add(a);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return la;
    }
    public double getAvisPartenariat(int idPartenariat){
        int nb=0;
        int nbtotat=0;
        for(AvisPartenariat avisPartenariat:afficher()){
            if(avisPartenariat.getIdPartenariat()==idPartenariat){
                nbtotat++;
                nb+=avisPartenariat.getNote();
            }
        }
        if(nbtotat==0){
            return 0;
        }
        else {
            return (double)nb/nbtotat;
        }

    }
}
