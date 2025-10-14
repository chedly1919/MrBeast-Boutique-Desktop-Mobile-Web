package services;

import javafx.scene.chart.XYChart;
import models.Cours;
import models.data;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import utils.MyDataBase;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.sql.*;
import java.util.Properties;

public class CoursService {
    private Connection connection;

    public CoursService() {
        connection = MyDataBase.getInstance().getconn();
    }



    public void ajouter(Cours cours) throws SQLException {
        String sql = "INSERT INTO cours (NomCours, DescriptionCours, ContenuCours,ImageCours, DureeCours) " +
                "VALUES (?, ?, ?,?,?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, cours.getNomCours());
        preparedStatement.setString(2, cours.getDescriptionCours());
        preparedStatement.setString(3, cours.getContenuCours()); // Assuming ContenuCours is a string

        String path1= data.pathImage;
        path1 = path1.replace("\\","\\\\");
        preparedStatement.setString(4,path1);
        preparedStatement.setDouble(5, cours.getDureeCours()); // Assuming DureeCours is a double
        preparedStatement.executeUpdate();
    }


    public void modifier(Cours cours) throws SQLException {
        String sql = "update cours set NomCours = ?, DescriptionCours = ?, DureeCours = ?, ContenuCours= ?, ImageCours= ? where idCours = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, cours.getNomCours());
        preparedStatement.setString(2, cours.getDescriptionCours());
        preparedStatement.setDouble(3, cours.getDureeCours());
        preparedStatement.setString(4, cours.getContenuCours());
        preparedStatement.setString(5, cours.getImageCours());
        preparedStatement.setInt(6, cours.getIdCours());
        preparedStatement.executeUpdate();
    }

    public void incrementLikesForCourse(int courseId) throws SQLException {
        // Requête SQL pour incrémenter le nombre de likes pour le cours spécifié
        String sql = "UPDATE cours SET aime = aime + 1 WHERE idCours = ?";
        // Utilisation d'un PreparedStatement pour éviter les problèmes de sécurité liés aux injections SQL
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, courseId); // Remplace le paramètre '?' dans la requête SQL par l'ID du cours
        // Exécute la requête SQL pour incrémenter le nombre de likes
        statement.executeUpdate();

    }

    public void incrementDisLikesForCourse(int courseId) throws SQLException {
        // Requête SQL pour incrémenter le nombre de likes pour le cours spécifié
        String sql = "UPDATE cours SET Dislike = Dislike + 1 WHERE idCours = ?";
        // Utilisation d'un PreparedStatement pour éviter les problèmes de sécurité liés aux injections SQL
        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setInt(1, courseId); // Remplace le paramètre '?' dans la requête SQL par l'ID du cours
        // Exécute la requête SQL pour incrémenter le nombre de likes
        statement.executeUpdate();

    }

    public void supprimer(int id) throws SQLException {
        String sql = "delete from cours where idCours = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        preparedStatement.executeUpdate();
    }

    public List<Cours> recuperer() throws SQLException {
        return null;
    }

    public List<Cours> afficher() throws SQLException {
        String sql = "SELECT * FROM cours";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        List<Cours> cours = new ArrayList<>();
        while (rs.next()) {
            Cours p = new Cours();
            p.setIdCours(rs.getInt("idCours"));
            p.setNomCours(rs.getString("NomCours"));
            p.setDescriptionCours(rs.getString("DescriptionCours"));
            p.setDureeCours(rs.getDouble("DureeCours"));
            p.setContenuCours(rs.getString("ContenuCours"));
            p.setImageCours(rs.getString("ImageCours"));
            p.setAime(rs.getInt("aime"));
            p.setDislike(rs.getInt("Dislike"));

            cours.add(p);
        }
        return cours;
    }



    public Cours afficherABDO() throws SQLException {
        String sql = "SELECT * FROM cours WHERE LOWER(NomCours) = LOWER('ABDO')";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        Cours cours = new Cours();
        while (rs.next()) {
            Cours p = new Cours();
            p.setIdCours(rs.getInt("idCours"));
            p.setNomCours(rs.getString("NomCours"));
            p.setDescriptionCours(rs.getString("DescriptionCours"));
            p.setDureeCours(rs.getDouble("DureeCours"));
            p.setContenuCours(rs.getString("ContenuCours"));
            p.setImageCours(rs.getString("ImageCours"));


            cours=p;
        }
        return cours;
    }

    public Cours afficherBRAS() throws SQLException {
        String sql = "SELECT * FROM cours WHERE LOWER(NomCours) = LOWER('BRAS')";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        Cours cours = new Cours();
        while (rs.next()) {
            Cours p = new Cours();
            p.setIdCours(rs.getInt("idCours"));
            p.setNomCours(rs.getString("NomCours"));
            p.setDescriptionCours(rs.getString("DescriptionCours"));
            p.setDureeCours(rs.getDouble("DureeCours"));
            p.setContenuCours(rs.getString("ContenuCours"));
            p.setImageCours(rs.getString("ImageCours"));


            cours=p;
        }
        return cours;
    }

    public List<Cours> getAll() {
        List<Cours> cours = new ArrayList<>();
        String qry = "SELECT * FROM cours";
        try {
            Statement stm = connection.createStatement();
            ResultSet rs = stm.executeQuery(qry);
            while (rs.next()) {
                Cours p = new Cours();
                p.setIdCours(rs.getInt("idCours"));
                p.setNomCours(rs.getString("NomCours"));
                p.setDescriptionCours(rs.getString("DescriptionCours"));
                p.setDureeCours(rs.getDouble("DureeCours"));
                p.setContenuCours(rs.getString("ContenuCours"));
                p.setImageCours(rs.getString("ImageCours"));
                p.setAime(rs.getInt("aime"));
                p.setDislike(rs.getInt("Dislike"));

                cours.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return cours;
    }

    public Cours afficherPOITRINE() throws SQLException {
        String sql = "SELECT * FROM cours WHERE LOWER(NomCours) = LOWER('POITRINE')";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        Cours cours = new Cours();
        while (rs.next()) {
            Cours p = new Cours();
            p.setIdCours(rs.getInt("idCours"));
            p.setNomCours(rs.getString("NomCours"));
            p.setDescriptionCours(rs.getString("DescriptionCours"));
            p.setDureeCours(rs.getDouble("DureeCours"));
            p.setContenuCours(rs.getString("ContenuCours"));
            p.setImageCours(rs.getString("ImageCours"));


            cours=p;
        }
        return cours;
    }

    public Cours afficherDOS() throws SQLException {
        String sql = "SELECT * FROM cours WHERE LOWER(NomCours) = LOWER('DOS')";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        Cours cours = new Cours();
        while (rs.next()) {
            Cours p = new Cours();
            p.setIdCours(rs.getInt("idCours"));
            p.setNomCours(rs.getString("NomCours"));
            p.setDescriptionCours(rs.getString("DescriptionCours"));
            p.setDureeCours(rs.getDouble("DureeCours"));
            p.setContenuCours(rs.getString("ContenuCours"));
            p.setImageCours(rs.getString("ImageCours"));


            cours=p;
        }
        return cours;
    }

    public Cours afficherEPAULES() throws SQLException {
        String sql = "SELECT * FROM cours WHERE LOWER(NomCours) = LOWER('EPAULES')";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        Cours cours = new Cours();
        while (rs.next()) {
            Cours p = new Cours();
            p.setIdCours(rs.getInt("idCours"));
            p.setNomCours(rs.getString("NomCours"));
            p.setDescriptionCours(rs.getString("DescriptionCours"));
            p.setDureeCours(rs.getDouble("DureeCours"));
            p.setContenuCours(rs.getString("ContenuCours"));
            p.setImageCours(rs.getString("ImageCours"));


            cours=p;
        }
        return cours;
    }

    public Cours afficherJAMBES() throws SQLException {
        String sql = "SELECT * FROM cours WHERE LOWER(NomCours) = LOWER('JAMBES')";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        Cours cours = new Cours();
        while (rs.next()) {
            Cours p = new Cours();
            p.setIdCours(rs.getInt("idCours"));
            p.setNomCours(rs.getString("NomCours"));
            p.setDescriptionCours(rs.getString("DescriptionCours"));
            p.setDureeCours(rs.getDouble("DureeCours"));
            p.setContenuCours(rs.getString("ContenuCours"));
            p.setImageCours(rs.getString("ImageCours"));


            cours=p;
        }
        return cours;
    }


    public XYChart.Series<String, Integer> chart() throws SQLException {
        String sql = "SELECT NomCours, aime FROM cours GROUP BY NomCours ORDER BY aime";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet rs = preparedStatement.executeQuery();

        XYChart.Series<String, Integer> chartData = new XYChart.Series<>();
        while (rs.next()) {
            String nomCours = rs.getString("NomCours");
            int aime = rs.getInt("aime");
            chartData.getData().add(new XYChart.Data<>(nomCours, aime));
        }

        return chartData;
    }

    public XYChart.Series<String, Integer> chart1() throws SQLException {
        String sql = "SELECT NomCours, Dislike FROM cours GROUP BY NomCours ORDER BY Dislike";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet rs = preparedStatement.executeQuery();

        XYChart.Series<String, Integer> chartData = new XYChart.Series<>();
        while (rs.next()) {
            String nomCours = rs.getString("NomCours");
            int Dislike = rs.getInt("Dislike");
            chartData.getData().add(new XYChart.Data<>(nomCours, Dislike));
        }

        return chartData;
    }

    public static class EmailSender {
        public void sendEmail(String email, String newPassword, String title, String contenu) {
            String from = "amamiaboubaker@gmail.com";
            String pass = "ijuw lise gred vcbg";
            // Configuration de la session SMTP pour l'envoi d'e-mails
            Properties props = System.getProperties();
            props.put("mail.smtp.ssl.protocols", "TLSv1.2");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.user", from);
            props.put("mail.smtp.password", pass);
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.ssl.trust", "smtp.gmail.com");
            // Création d'une nouvelle session SMTP
            Session session = Session.getDefaultInstance(props);

            try {
                // Création du message
                MimeMessage message = new MimeMessage(session);
                message.setFrom(new InternetAddress(from));
                message.addRecipient(Message.RecipientType.TO, new InternetAddress(email)); // Adresse e-mail du destinataire
                message.setSubject(title);
                message.setText(contenu);

                // Envoi du message
                Transport transport = session.getTransport("smtp");
                transport.connect("smtp.gmail.com", "amamiaboubaker@gmail.com", "ijuw lise gred vcbg");
                transport.sendMessage(message, message.getAllRecipients());
                transport.close();

                System.out.println("E-mail envoyé avec succès à " + email + " avec le nouveau cours.");
            } catch (MessagingException e) {
                e.printStackTrace();
                System.err.println("Erreur lors de l'envoi de l'e-mail à " + email + " : " + e.getMessage());
            }
        }
    }



}
