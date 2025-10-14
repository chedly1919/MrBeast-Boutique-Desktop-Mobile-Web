package models;


import services.ServicePartenariat;

public class AvisPartenariat {
    private int id;
    private int idUser;
    private String commentaire;
    private int note;
    private int idPartenariat;

    public AvisPartenariat() {
    }

    public AvisPartenariat(int idUser, String commentaire, int note, int idPartenariat) {
        this.idUser = idUser;
        this.commentaire = commentaire;
        this.note = note;
        this.idPartenariat = idPartenariat;
    }

    public AvisPartenariat(int id, int idUser, String commentaire, int note, int idPartenariat) {
        this.id = id;
        this.idUser = idUser;
        this.commentaire = commentaire;
        this.note = note;
        this.idPartenariat = idPartenariat;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getCommentaire() {
        return commentaire;
    }

    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }

    public int getNote() {
        return note;
    }

    public void setNote(int note) {
        this.note = note;
    }

    public int getIdPartenariat() {
        return idPartenariat;
    }

    public void setIdPartenariat(int idPartenariat) {
        this.idPartenariat = idPartenariat;
    }
    ServicePartenariat servicePartenariat=new ServicePartenariat();
    @Override
    public String toString() {
        return "User="+idUser//"User="+serviceUser.getById(idUser).getNom()
                +" Commentaire="+commentaire
                +" Note="+note+" Partenariat="
                +servicePartenariat.getById(idPartenariat).getNom();
    }
}
