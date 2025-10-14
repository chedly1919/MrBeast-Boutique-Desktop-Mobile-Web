package services;



import models.Partenariat;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ServicePartenariat {
    Connection cnx;
    public ServicePartenariat(){
        cnx= MyDataBase.getInstance().getconn();
    }

    public void ajouter(Partenariat partenariat) {
        try{
            String query="INSERT INTO `partenariat`" +
                    "( `nom`, `description`," +
                    " `date_debut`, `date_fin`," +
                    " `image`, `facebook_url`," +
                    " `instagram_url`) " +
                    "VALUES (?,?,?,?,?,?,?)";
            PreparedStatement pst=cnx.prepareStatement(query);
            pst.setString(1,partenariat.getNom());
            pst.setString(2,partenariat.getDescription());
            pst.setDate(3,new Date(partenariat.getDateDebut().getTime()));
            pst.setDate(4,new Date(partenariat.getDateFin().getTime()));
            pst.setString(5,partenariat.getImage());
            pst.setString(6,partenariat.getFacebookURL());
            pst.setString(7,partenariat.getInstagramURL());
            pst.executeUpdate();
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }




    }

    public void modifier(Partenariat partenariat) {
        try{
            String query="UPDATE `partenariat` SET " +
                    "`nom`=?," +
                    "`description`=?," +
                    "`date_debut`=?," +
                    "`date_fin`=?," +
                    "`image`=?," +
                    "`facebook_url`=?," +
                    "`instagram_url`=? WHERE id=?";
            PreparedStatement pst=cnx.prepareStatement(query);
            pst.setString(1,partenariat.getNom());
            pst.setString(2,partenariat.getDescription());
            pst.setDate(3,new Date(partenariat.getDateDebut().getTime()));
            pst.setDate(4,new Date(partenariat.getDateFin().getTime()));
            pst.setString(5,partenariat.getImage());
            pst.setString(6,partenariat.getFacebookURL());
            pst.setString(7,partenariat.getInstagramURL());
            pst.setInt(8,partenariat.getId());
            pst.executeUpdate();
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public void supprimer(int id) {
        try{
            String query="DELETE FROM `partenariat` WHERE id=?";
            PreparedStatement pst=cnx.prepareStatement(query);
            pst.setInt(1,id);
            pst.executeUpdate();
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    public List<Partenariat> afficher() {
        List<Partenariat> lp=new ArrayList<>();
        try{
            String query="SELECT * FROM `partenariat`";
            Statement st= cnx.createStatement();
            ResultSet rs=st.executeQuery(query);
            while(rs.next()){
                Partenariat p=new Partenariat();
                p.setId(rs.getInt("id"));
                p.setNom(rs.getString("nom"));
                p.setDescription(rs.getString("description"));
                p.setImage(rs.getString("image"));
                p.setFacebookURL(rs.getString("facebook_url"));
                p.setInstagramURL(rs.getString("instagram_url"));
                p.setDateDebut(rs.getDate("date_debut"));
                p.setDateFin(rs.getDate("date_fin"));
                lp.add(p);
            }
        }
        catch (SQLException e){
            System.out.println(e.getMessage());
        }

        return lp;
    }
    public List<Partenariat> triParCritere(String critere){
        switch (critere){
            case "Nom":
                return afficher().stream().sorted(Comparator.comparing(Partenariat::getNom)).collect(Collectors.toList());

            case "Description":
                return afficher().stream().sorted(Comparator.comparing(Partenariat::getDescription)).collect(Collectors.toList());
            case "Date Debut":
                return afficher().stream().sorted(Comparator.comparing(Partenariat::getDateDebut)).collect(Collectors.toList());
            case "Date Fin":
                return afficher().stream().sorted(Comparator.comparing(Partenariat::getDateFin)).collect(Collectors.toList());
        }
        return afficher();
    }
    public Partenariat getById(int id){
        return afficher().stream().filter(p->p.getId()==id).findFirst().orElse(null);
    }
}
