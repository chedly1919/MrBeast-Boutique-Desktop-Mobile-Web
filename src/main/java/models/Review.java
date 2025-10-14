package models;

public class Review {

    int idCommentaire,idCours;
    String ContenuCommentaire;


    public Review(int idCommentaire, int idCours, String contenuCommentaire) {
        this.idCommentaire = idCommentaire;
        this.idCours = idCours;
        ContenuCommentaire = contenuCommentaire;
    }

    public Review(int idCours, String contenuCommentaire) {
        this.idCours = idCours;
        ContenuCommentaire = contenuCommentaire;
    }

    public Review() {
    }

    public int getIdCommentaire() {
        return idCommentaire;
    }

    public void setIdCommentaire(int idCommentaire) {
        this.idCommentaire = idCommentaire;
    }

    public int getIdCours() {
        return idCours;
    }

    public void setIdCours(int idCours) {
        this.idCours = idCours;
    }

    public String getContenuCommentaire() {
        return ContenuCommentaire;
    }

    public void setContenuCommentaire(String contenuCommentaire) {
        ContenuCommentaire = contenuCommentaire;
    }

    @Override
    public String toString() {
        return "Review{" +
                "idCommentaire=" + idCommentaire +
                ", idCours=" + idCours +
                ", ContenuCommentaire='" + ContenuCommentaire + '\'' +
                '}';
    }
}
