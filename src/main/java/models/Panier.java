package models;

import java.io.Serializable;

public class Panier implements Serializable {

    private int id ;
    private String NomProduit ;
    private int quantite ;
    private String etat ;
    private double prix ;

    public Panier() {


    }

    public Panier(int id, String nomProduit, int quantite, String etat, double prix) {
        this.id = id;
        NomProduit = nomProduit;
        this.quantite = quantite;
        this.etat = etat;
        this.prix = prix;
    }

    public Panier(String nomProduit, int quantite, String etat, double prix) {
        NomProduit = nomProduit;
        this.quantite = quantite;
        this.etat = etat;
        this.prix = prix;
    }

    public Panier(int id) {
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomProduit() {
        return NomProduit;
    }

    public void setNomProduit(String nomProduit) {
        NomProduit = nomProduit;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
    }

    public double getPrix() {
        return prix;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    @Override
    public String toString() {
        return "Panier{" +
                "id=" + id +
                ", NomProduit='" + NomProduit + '\'' +
                ", quantite=" + quantite +
                ", etat='" + etat + '\'' +
                ", prix=" + prix +
                '}';
    }



    public int size() {
        return 0;
    }

    public Panier get(int index) {
        Panier o = null;
        return null;
    }


}
