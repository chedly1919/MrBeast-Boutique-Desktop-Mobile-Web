package models;

public class Produit {

    private int id_produit;
    private String nomp ;
    private String descriptionp ;
    private Double prixp;
    private int  stockp;
    private String imagep;
    private String nomc;

    private int promotion ;

    public Produit(int id_produit, String nomp, String descriptionp, Double prixp, int stockp, String imagep, String nomc) {
        this.id_produit = id_produit;
        this.nomp = nomp;
        this.descriptionp = descriptionp;
        this.prixp = prixp;
        this.stockp = stockp;
        this.imagep = imagep;
        this.nomc = nomc;
    }

    public Produit(String nomp, String descriptionp, Double prixp, int stockp, String imagep, String nomc) {
        this.nomp = nomp;
        this.descriptionp = descriptionp;
        this.prixp = prixp;
        this.stockp = stockp;
        this.imagep = imagep;
        this.nomc = nomc;
    }

    public Produit() {
    }

    public int getId_produit() {
        return id_produit;
    }

    public void setId_produit(int id_produit) {
        this.id_produit = id_produit;
    }

    public String getNomp() {
        return nomp;
    }

    public void setNomp(String nomp) {
        this.nomp = nomp;
    }

    public String getDescriptionp() {
        return descriptionp;
    }

    public void setDescriptionp(String descriptionp) {
        this.descriptionp = descriptionp;
    }

    public Double getPrixp() {
        return prixp;
    }

    public void setPrixp(Double prixp) {
        this.prixp = prixp;
    }

    public int getStockp() {
        return stockp;
    }

    public void setStockp(int stockp) {
        this.stockp = stockp;
    }

    public String getImagep() {
        return imagep;
    }

    public void setImagep(String imagep) {
        this.imagep = imagep;
    }

    public String getNomc() {
        return nomc;
    }

    public void setNomc(String nomc) {
        this.nomc = nomc;
    }


    public int getPromotion() {
        return promotion;
    }

    public void setPromotion(int promotion) {
        this.promotion = promotion;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "id_produit=" + id_produit +
                ", nomp='" + nomp + '\'' +
                ", descriptionp='" + descriptionp + '\'' +
                ", prixp=" + prixp +
                ", stockp=" + stockp +
                ", imagep='" + imagep + '\'' +
                ", nomc='" + nomc + '\'' +
                '}';
    }
}
