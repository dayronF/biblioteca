package repository;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;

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

    public static List<Socios> listarSocios() {

        String sql = "SELECT * FROM SOCIOS";

        List<Socios> socios = new ArrayList<>();

        try (Connection connection = Conexion.getConnection()) {

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                socios.add(new Socios(
                        resultSet.getInt("ID"),
                        resultSet.getString("NOMBRE"),
                        resultSet.getString("Apellido"),
                        resultSet.getInt("DNI"),
                        resultSet.getInt("Telefono")

                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return socios;
    }

    // Buscar por dni

    public Socios buscarPorDNI(int dni) {

        String sql = "SELECT * FROM socios WHERE dni = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, dni);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Socios socio = new Socios(dni, sql, sql, dni, dni);
                socio.setId(rs.getInt("id"));
                socio.setNombre(rs.getString("nombre"));
                socio.setApellido(rs.getString("apellido"));
                socio.setDni(rs.getInt("dni"));
                socio.setTelefono(rs.getInt("telefono"));
                return socio;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // actualizar

    public static void actualizarSocio(Socios socio) {

        String sql = "UPDATE socios SET nombre = ?, apellido = ?, dni = ?, telefono = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);

            ps.setString(1, socio.getNombre());
            ps.setString(2, socio.getApellido());
            ps.setInt(3, socio.getDni());
            ps.setInt(4, socio.getTelefono());
            ps.setInt(5, socio.getId());

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Socio actualizado correctamente.");
            } else {
                System.out.println("No se encontró un socio con ese ID.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // elimina

    public static void eliminarSocio(int id) {

        String sql = "DELETE FROM socios WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, id);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Socio eliminado correctamente.");
            } else {
                System.out.println("No existe un socio con ese ID.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
