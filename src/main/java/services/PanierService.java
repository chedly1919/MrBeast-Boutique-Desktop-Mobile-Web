package services;

import models.Panier;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PanierService  {

    private Connection connection;
    public PanierService(){
        connection= MyDataBase.getInstance().getconn();

    }


    public void ajouter(Panier pa) {
        String requete= "insert into panier (NomProduit,quantite,etat,prix) values (?,?,?,?)";
        try {
            PreparedStatement pst = connection.prepareStatement(requete);

            pst.setString(1, pa.getNomProduit());
            pst.setInt(2, pa.getQuantite());
            pst.setString(3, pa.getEtat());
            pst.setDouble(4,pa.getPrix());

            pst.executeUpdate();
            System.out.println("Produit ajouté au panier avec succes");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void supprimer(Panier pa) {
        String requete="DELETE FROM panier WHERE id=?";
        try {
            PreparedStatement pst= connection.prepareStatement(requete);
            pst.setInt(1, pa.getId());
            pst.executeUpdate();
            System.out.println("Panier supprimé avec succes");
        } catch (SQLException e){
            System.err.println(e.getMessage());
            System.out.println("Panier non supprimé!");
        }
    }
/*
    public List<Panier> afficher() throws SQLException {
        String requete = "select * from panier";
        List<Panier> list = new ArrayList<>();

        // Ajustez cette partie pour déclarer la SQLException
        try (Statement ste = connection.createStatement();
             ResultSet rs = ste.executeQuery(requete)) {
            while (rs.next()) {
                Panier pa = new Panier(rs.getInt("id"), rs.getString("NomProduit"), rs.getInt("quantite"), rs.getString("etat"), rs.getDouble("prix"));
                list.add(pa);
            }
        } catch (SQLException e) {
            throw new SQLException("Erreur lors de la récupération des paniers", e);
        }

        System.out.println(list.toString());
        return list;
    }

*/




    public List<Panier> afficher() throws SQLException {
        String requete = "select * from panier";
        List<Panier> list = new ArrayList<>();
        try {
            Statement ste = connection.createStatement();
            ResultSet rs = ste.executeQuery(requete);
            while (rs.next()) {
                Panier pa = new Panier(rs.getInt("id"), rs.getString("NomProduit"), rs.getInt("quantite"), rs.getString("etat"), rs.getDouble("prix"));
                list.add(pa);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println(list.toString());
        return list;
    }

    public void modifier(Panier pa) {
        String req = "UPDATE Panier SET NomProduit = ?, quantite = ?, etat = ?, prix = ? WHERE id = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(req);

            ps.setString( 1,   pa.getNomProduit());
            ps.setInt(   2,   pa.getQuantite());
            ps.setString(   3,   pa.getEtat());
            ps.setDouble( 4,   pa.getPrix());
            ps.setInt(   5,   pa.getId());


            ps.executeUpdate();
            System.out.println("Panier modifié avec succes");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println("Modification non effectuée : ERREUR !");
        }
    }


}

