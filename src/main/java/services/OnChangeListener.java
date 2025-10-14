package services;


import models.Partenariat;

public interface OnChangeListener {
    void onSupprimerClicked();
    void onModifierClicked(Partenariat p);
    void onCardClick(int idPartenariat);
}
