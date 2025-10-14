package models;

import java.util.Date;
import java.util.Objects;

public class Partenariat {
    private int id;
    private String nom;
    private String description;
    private Date dateDebut;
    private Date dateFin;
    private String image;
    private String facebookURL;
    private String instagramURL;


    public static int getIdpart() {
        return idpart;
    }

    public static void setIdpart(int idpart) {
        Partenariat.idpart = idpart;
    }

    private static int idpart;

    public Partenariat() {
    }

    public Partenariat(String nom, String description, Date dateDebut, Date dateFin, String image, String facebookURL, String instagramURL) {
        this.nom = nom;
        this.description = description;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.image = image;
        this.facebookURL = facebookURL;
        this.instagramURL = instagramURL;
    }

    public Partenariat(int id, String nom, String description, Date dateDebut, Date dateFin, String image, String facebookURL, String instagramURL) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.image = image;
        this.facebookURL = facebookURL;
        this.instagramURL = instagramURL;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getFacebookURL() {
        return facebookURL;
    }

    public void setFacebookURL(String facebookURL) {
        this.facebookURL = facebookURL;
    }

    public String getInstagramURL() {
        return instagramURL;
    }

    public void setInstagramURL(String instagramURL) {
        this.instagramURL = instagramURL;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Partenariat that)) return false;
        return getId() == that.getId() && Objects.equals(getNom(), that.getNom()) && Objects.equals(getDescription(), that.getDescription()) && Objects.equals(getFacebookURL(), that.getFacebookURL()) && Objects.equals(getInstagramURL(), that.getInstagramURL());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNom(), getDescription(), getFacebookURL(), getInstagramURL());
    }

    @Override
    public String toString() {
        return "Partenariat{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", description='" + description + '\'' +
                ", dateDebut=" + dateDebut +
                ", dateFin=" + dateFin +
                ", image='" + image + '\'' +
                ", facebookURL='" + facebookURL + '\'' +
                ", instagramURL='" + instagramURL + '\'' +
                '}';
    }
}
