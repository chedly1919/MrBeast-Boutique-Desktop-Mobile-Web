package models;

public class Cours {
    int idCours,aime,Dislike;
    String NomCours , DescriptionCours , ContenuCours  ,ImageCours;

    Double DureeCours;

    public Cours() {
    }

    public Cours(int idCours, String nomCours, String descriptionCours, String contenuCours, String imageCours, Double dureeCours) {
        this.idCours = idCours;
        this.aime = 0;
        Dislike = 0;
        NomCours = nomCours;
        DescriptionCours = descriptionCours;
        ContenuCours = contenuCours;
        ImageCours = imageCours;
        DureeCours = dureeCours;
    }

    public Cours(String nomCours, String descriptionCours, String contenuCours, String imageCours, Double dureeCours) {
        this.aime = 0;
        Dislike = 0;
        NomCours = nomCours;
        DescriptionCours = descriptionCours;
        ContenuCours = contenuCours;
        ImageCours = imageCours;
        DureeCours = dureeCours;
    }

    public int getIdCours() {
        return idCours;
    }

    public void setIdCours(int idCours) {
        this.idCours = idCours;
    }

    public int getAime() {
        return aime;
    }

    public void setAime(int aime) {
        this.aime = aime;
    }

    public int getDislike() {
        return Dislike;
    }

    public void setDislike(int dislike) {
        Dislike = dislike;
    }

    public String getNomCours() {
        return NomCours;
    }

    public void setNomCours(String nomCours) {
        NomCours = nomCours;
    }

    public String getDescriptionCours() {
        return DescriptionCours;
    }

    public void setDescriptionCours(String descriptionCours) {
        DescriptionCours = descriptionCours;
    }

    public String getContenuCours() {
        return ContenuCours;
    }

    public void setContenuCours(String contenuCours) {
        ContenuCours = contenuCours;
    }



    public String getImageCours() {
        return ImageCours;
    }

    public void setImageCours(String imageCours) {
        ImageCours = imageCours;
    }

    public Double getDureeCours() {
        return DureeCours;
    }

    public void setDureeCours(Double dureeCours) {
        DureeCours = dureeCours;
    }

    @Override
    public String toString() {
        return "Cours{" +
                "idCours=" + idCours +
                ", aime=" + aime +
                ", Dislike=" + Dislike +
                ", NomCours='" + NomCours + '\'' +
                ", DescriptionCours='" + DescriptionCours + '\'' +
                ", ContenuCours='" + ContenuCours + '\'' +
                ", ImageCours='" + ImageCours + '\'' +
                ", DureeCours=" + DureeCours +
                '}';
    }
}
