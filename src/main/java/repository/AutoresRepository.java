package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Autores;

public class AutoresRepository {

    // Insertar

    public void insertarAutor(Autores autores) {

        String sql = "INSERT INTO autores(nombre, nacionalidad) VALUES(?,?)";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, autores.getNombre());
            preparedStatement.setString(2, autores.getNacionalidad());
            preparedStatement.executeUpdate();
            System.out.print("Autor registrado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // lista

    public static List<Autores> listarAutores() {

        String sql = "SELECT * FROM AUTORES";

        List<Autores> autores = new ArrayList<>();

        try (Connection connection = Conexion.getConnection()) {

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                autores.add(new Autores(
                        resultSet.getInt("ID"),
                        resultSet.getString("nombre"),
                        resultSet.getString("nacionalidad")

                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return autores;
    };

}
