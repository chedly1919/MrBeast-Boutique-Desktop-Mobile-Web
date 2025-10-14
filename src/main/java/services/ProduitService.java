package services;

import models.Produit;
import models.data;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProduitService {

    private Connection connection;
    public ProduitService() {
        connection = MyDataBase.getInstance().getconn();

    }
    public void ajouter(Produit produit) throws SQLException {

        String sql = "INSERT INTO produit (id_produit,nomp,descriptionp,prixp,stockp,imagep,nomc,promotion) " +
                "VALUES (?,?, ?, ?, ?,?,?,0)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, produit.getId_produit());
        preparedStatement.setString(2, produit.getNomp());
        preparedStatement.setString(3, produit.getDescriptionp());
        preparedStatement.setDouble(4, produit.getPrixp());
        preparedStatement.setInt(5, produit.getStockp());
        String path= data.path;
        path = path.replace("\\","\\\\");
        preparedStatement.setString(6,path);
        preparedStatement.setString(7, produit.getNomc());
        preparedStatement.executeUpdate();
    }

    public void modifier(Produit produit) throws SQLException {

        String sql = "UPDATE Produit SET nomp = ?, descriptionp = ?, prixp = ?, stockp = ?,imagep = ?, nomc = ? WHERE id_produit = ?";
        PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
        preparedStatement.setString(1, produit.getNomp());
        preparedStatement.setString(2, produit.getDescriptionp());
        preparedStatement.setDouble(3, produit.getPrixp());
        preparedStatement.setInt(4, produit.getStockp());
        preparedStatement.setString(5, produit.getImagep());
        preparedStatement.setString(6, produit.getNomc());
        preparedStatement.setInt(7, produit.getId_produit());
        preparedStatement.executeUpdate();

    }

    public void supprimerP(Produit p) throws SQLException {

        String req = "DELETE FROM `Produit` WHERE id_produit=?";
        PreparedStatement preparedStatement = this.connection.prepareStatement(req);
        preparedStatement.setInt(1, p.getId_produit());
        preparedStatement.executeUpdate();

    }

    public void supprimer(int id_produit) throws SQLException {

        String req = "DELETE FROM `Produit` WHERE id_produit=?";
        PreparedStatement preparedStatement = this.connection.prepareStatement(req);
        preparedStatement.setInt(1, id_produit);
        preparedStatement.executeUpdate();

    }

    public List<Produit> afficher() throws SQLException {
        String req = "select * from produit";
        List<Produit> produits = new ArrayList();
        Statement st = this.connection.createStatement();
        ResultSet rs = st.executeQuery(req);

        while (rs.next()) {
            Produit p = new Produit();
            p.setId_produit(rs.getInt("id_produit"));
            p.setNomp(rs.getString("nomp"));
            p.setDescriptionp(rs.getString("descriptionp"));
            p.setPrixp(rs.getDouble("prixp"));
            p.setStockp(rs.getInt("stockp"));
            p.setImagep(rs.getString("imagep"));
            p.setNomc(rs.getString("nomc"));
            p.setPromotion(rs.getInt("promotion"));
            produits.add(p);
        }
        return produits;
    }

    public void modifierPromotion(int por ,int id) throws SQLException {

        String sql = "UPDATE Produit SET promotion = ? WHERE id_produit = ?";
        PreparedStatement preparedStatement = this.connection.prepareStatement(sql);
        preparedStatement.setInt(1, por);
        preparedStatement.setInt(2, id);

        preparedStatement.executeUpdate();

    }

    public String getImageFromNomProduit(String nomProduit) {
        String imageP = null;

        String req = "SELECT pr.imagep FROM produit pr " +
                "JOIN panier pa " +
                "ON pr.nomp = pa.nomProduit " +
                "WHERE pa.nomProduit = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(req);
            ps.setString(1, nomProduit);
            ResultSet rst = ps.executeQuery();
            if (rst.next()) {
                imageP = rst.getString("imagep");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return imageP;
    }

    public int getNombreCatParProduct(String nom) throws SQLException {
        String req = "select count(*) As nbr from produit where nomc='"+nom+"'";
        int nbr =0;
        Statement st = this.connection.createStatement();
        ResultSet rs = st.executeQuery(req);

        while (rs.next()) {
            nbr =rs.getInt("nbr");

        }
        return nbr;
    }



    public String getNomFromIdProduit(int id) {
        String nom = null;

        String req = "SELECT nomp FROM produit WHERE id_produit = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(req);
            ps.setInt(1, id);
            ResultSet rst = ps.executeQuery();
            while (rst.next()) {
                nom = rst.getString("nomp");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        System.out.println(nom);
        return nom;
    }
    public float getPrixFromIdProduit(int id) {
        float prix = 0.0f;

        String req = "SELECT * FROM produit WHERE id_produit = ?";
        try {
            PreparedStatement ps = connection.prepareStatement(req);
            ps.setInt(1, id);
            ResultSet rst = ps.executeQuery();
            while (rst.next()) {
                prix = rst.getFloat("prixp");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return prix;
    }

}
