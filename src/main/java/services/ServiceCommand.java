/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package services;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import models.Command;
import models.Panier;
import utils.MyDataBase;

/**
 *
 * @author medmo
 */
public class ServiceCommand implements InterfaceServiceCommand{
    Statement ste;
    List<Panier> paniers = new ArrayList<>();

    Connection conn = MyDataBase.getInstance().getconn();


    @Override
    public void ajouter(Command c) {
        try {
            String req = "INSERT INTO `command` (`id`, `comDate`, `totalCost`, `payMethod`, `livMethod`, `etatCommande`) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(req);
            ps.setInt(1, c.getIdPanier().getId());
            ps.setString(2, c.getComDate());
            ps.setDouble(3, c.getTotalCost());
            ps.setString(4, c.getPayMethod());
            ps.setString(5, c.getLivMethod());
            ps.setString(6, c.getEtatCommande());

            ps.executeUpdate();

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }

    }


    @Override
    public void supprimer(int id_command) throws SQLException {
        PreparedStatement stmt = null;
        try {

            // Préparation de la requête de suppression
            String sql = "DELETE FROM command WHERE id_command = ?";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id_command);

            // Exécution de la requête
            int result = stmt.executeUpdate();

            if (result > 0) {
                System.out.println("La commande avec l'ID " + id_command + " a été supprimée.");
            } else {
                System.out.println("Aucune commande avec l'ID " + id_command + " n'a été trouvée.");
            }

        } catch (SQLException ex) {
            System.err.println("Une erreur s'est produite lors de la suppression de la commande : " + ex.getMessage());
        }
    }

    public Panier getPanierById(int id) {
        Panier panier = null;
        try {
            String req = "SELECT * FROM panier WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(req);
            ps.setInt(1, id);
            ResultSet result = ps.executeQuery();

            if (result.next()) {
                // Assuming Panier has a constructor that takes all necessary fields
                panier = new Panier(
                        result.getInt("id"),
                        result.getString("nomProduit"),
                        result.getInt("quantite"),
                        result.getString("etat"),
                        result.getDouble("prix")

                );
            }
            System.out.println("Panier by ID: " + panier);

        } catch (SQLException ex) {
            System.out.println(ex);
        }
        return panier;
    }



    @Override
    public List<Command> afficherCommands() throws SQLException {
        List<Command> comds = new ArrayList<>();
        try {
            String req = "SELECT * FROM command " +
                    "JOIN panier ON command.id = panier.id";
            ste=conn.createStatement();
            ResultSet result = ste.executeQuery(req);

            while (result.next()) {
                int id_commande = result.getInt("id_command");
                int id_pan_id = result.getInt("id"); // Assuming "id" is the column containing the Panier ID
                Panier panier = getPanierById(id_pan_id);
                System.out.println(panier);

                String comDate = result.getString("comDate");
                float totCost = result.getFloat("totalCost");
                String payM = result.getString("payMethod");
                String livM = result.getString("livMethod");
                String etat = result.getString("etatCommande");
                Command resultCommand =new Command();
                resultCommand.setId_command(id_commande);
                resultCommand.setId(panier);
                resultCommand.setComDate(comDate);
                resultCommand.setTotalCost(totCost);
                resultCommand.setPayMethod(payM);
                resultCommand.setLivMethod(livM);
                resultCommand.setEtatCommande(etat);
                System.out.println(resultCommand);

                comds.add(resultCommand);
            }
            System.out.println(comds);

        } catch (SQLException ex) {
            System.out.println(ex);
        }
        return comds;
    }

    @Override
    public void modifierCommand(Command c) throws SQLException {
        try {
            String req = "UPDATE `command` SET `etatCommande` = '" + c.getEtatCommande()+ "' WHERE `command`.`id_command` = " + c.getId_command();
            Statement st = conn.createStatement();
            st.executeUpdate(req);
            System.out.println("Command updated !");
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public List<Command> chercherCommands(String keyword) throws SQLException {
        List<Command> searchResults = new ArrayList<>();

        // Implémentez ici la logique de recherche dans votre base de données
        // Utilisez la variable 'keyword' pour effectuer la recherche

        // Exemple de recherche factice
        List<Command> allCommands = afficherCommands();
        for (Command command : allCommands) {
            if (commandContainsKeyword(command, keyword)) {
                searchResults.add(command);
            }
        }

        return searchResults;
    }

    private boolean commandContainsKeyword(Command command, String keyword) {
        // Vous pouvez ajuster cette méthode pour vérifier tous les champs de l'objet Command
        // dans lesquels vous souhaitez effectuer la recherche

        String lowerKeyword = keyword.toLowerCase();

        return command.getComDate().toLowerCase().contains(lowerKeyword) ||
                String.valueOf(command.getTotalCost()).contains(lowerKeyword) ||
                command.getPayMethod().toLowerCase().contains(lowerKeyword) ||
                command.getLivMethod().toLowerCase().contains(lowerKeyword) ||
                command.getEtatCommande().toLowerCase().contains(lowerKeyword);
    }

}
