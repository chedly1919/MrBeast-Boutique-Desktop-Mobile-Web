package services;

import models.Cours;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface IService<T> {
    void registerUser(Connection connection, T user) throws SQLException;

}
