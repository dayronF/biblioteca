package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Libros;
import model.Socios;

public class SociosRepository {
    public static void InsertarSocios(Socios socios) {

        String sql = "INSERT INTO socios(nombre,apellido,dni,telefono) VALUES(?,?,?,?)";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, socios.getNombre());
            preparedStatement.setString(2, socios.getApellido());
            preparedStatement.setInt(3, socios.getDni());
            preparedStatement.setInt(4, socios.getTelefono());
            preparedStatement.executeUpdate();
            System.out.print("Socio registrado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // toodos los socios

    public static void listarSocios() {

        String sql = "SELECT * FROM socios";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("LISTA DE SOCIOS");

            while (rs.next()) {
                System.out.println("---------------------------");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Apellido: " + rs.getString("apellido"));
                System.out.println("DNI: " + rs.getInt("dni"));
                System.out.println("Teléfono: " + rs.getInt("telefono"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Buscar por dni

    public Socios buscarPorDNI(int dni) {

        String sql = "SELECT * FROM libros WHERE isbn = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, dni);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Socios socios = new Socios(dni, sql, sql, dni, dni);
                socios.setDni(rs.getInt("isbn"));
                socios.setApellido(sql);
                


                return socios;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; // si no existe
    }

    

}
