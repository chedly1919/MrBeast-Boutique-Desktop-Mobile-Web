package services;

import models.Cours;
import models.Review;
import utils.MyDataBase;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;


public class ReviewService {

    private Connection connection;

    public ReviewService() {
        connection = MyDataBase.getInstance().getconn();
    }

    public void ajouterReview(Review review) throws SQLException {
        String sql = "INSERT INTO review (idCours, ContenuCommentaire) VALUES (?, ?)";
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            preparedStatement.setInt(1, review.getIdCours());
            preparedStatement.setString(2, review.getContenuCommentaire());
            preparedStatement.executeUpdate();
        }
    }


    public List<Review> afficherR() throws SQLException {
        String sql = "SELECT * FROM review";
        Statement statement = connection.createStatement();
        ResultSet rs = statement.executeQuery(sql);
        List<Review> review = new ArrayList<>();
        while (rs.next()) {
            Review p = new Review();
            p.setIdCommentaire(rs.getInt("idCommentaire"));
            p.setIdCours(rs.getInt("idCours"));
            p.setContenuCommentaire(rs.getString("ContenuCommentaire"));

            review.add(p);
        }
        return review;
    }


    public void modifierReview(Review review) throws SQLException {
        String sql = "update review set ContenuCommentaire = ?, idCours=? where idCommentaire = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, review.getContenuCommentaire());
        preparedStatement.setInt(2, review.getIdCours());
        preparedStatement.setInt(3, review.getIdCommentaire());
        preparedStatement.executeUpdate();
    }


    public void supprimerReview(int id) throws SQLException {
        String sql = "delete from review where idCommentaire = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1, id);
        preparedStatement.executeUpdate();
    }


}

