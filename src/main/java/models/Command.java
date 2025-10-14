/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

/**
 *
 * @author medmo
 */
public class Command {
    private int id_command;
    private Panier panierId;

    private String comDate;
    private float totalCost;
    private String payMethod;
    private String livMethod;
    private String etatCommande;

    public Command() {
    }

    public Command(int id_command, Panier panierId, String comDate, float totalCost, String payMethod, String livMethod, String etatCommande) {
        this.id_command = id_command;
        this.panierId = panierId;
        this.comDate = comDate;
        this.totalCost = totalCost;
        this.payMethod = payMethod;
        this.livMethod = livMethod;
        this.etatCommande = etatCommande;
    }

    public Command(Panier panierId, String comDate, float totalCost, String payMethod, String livMethod, String etatCommande) {
        this.panierId = panierId;
        this.comDate = comDate;
        this.totalCost = totalCost;
        this.payMethod = payMethod;
        this.livMethod = livMethod;
        this.etatCommande = etatCommande;
    }



    public int getId_command() {
        return id_command;
    }

    public void setId_command(int id_command) {
        this.id_command = id_command;
    }

    public Panier getIdPanier() {
        return panierId;
    }

    public void setId(Panier panierId) {
        this.panierId = panierId;
    }

    public String getComDate() {
        return comDate;
    }

    public void setComDate(String comDate) {
        this.comDate = comDate;
    }

    public float getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(float totalCost) {
        this.totalCost = totalCost;
    }

    public String getPayMethod() {
        return payMethod;
    }

    public void setPayMethod(String payMethod) {
        this.payMethod = payMethod;
    }

    public String getLivMethod() {
        return livMethod;
    }

    public void setLivMethod(String livMethod) {
        this.livMethod = livMethod;
    }

    public String getEtatCommande() {
        return etatCommande;
    }

    public void setEtatCommande(String etatCommande) {
        this.etatCommande = etatCommande;
    }

    @Override
    public String toString() {
        return "Command{" +
                "id_command=" + id_command +
                ", id=" + panierId +
                ", comDate='" + comDate + '\'' +
                ", totalCost=" + totalCost +
                ", payMethod='" + payMethod + '\'' +
                ", livMethod='" + livMethod + '\'' +
                ", etatCommande='" + etatCommande + '\'' +
                '}';
    }
}
