package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.Conexion;
import model.Prestamos;

public class PrestamoRepository {

    // Insertar

    public static void insertarPrestamo(Prestamos prestamos, int libro_isbn, int socio_id) {

        String sql = "INSERT INTO prestamos(libro_isbn, socio_id , fecha_prestamo,fecha_devolucion_prevista,fecha_devolucion_real,estado ) VALUES(?,?,?,?,?,?)";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, prestamos.getLibro_isbn());
            preparedStatement.setInt(2, prestamos.getSocio_id());
            preparedStatement.setString(3, prestamos.getFecha_prestamo());
            preparedStatement.setString(4, prestamos.getFecha_devolucion_prevista());
            preparedStatement.setString(5, prestamos.getFecha_devolucion_real());
            preparedStatement.setString(6, prestamos.getEstado());

            preparedStatement.executeUpdate();
            System.out.print("Prestamo registrado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LibroPrestado

    public static void listarPrestamosPorSocio(int socioId) {

        String sql = "SELECT * FROM prestamos WHERE socio_id = ?";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, socioId);

            ResultSet rs = ps.executeQuery();

            System.out.println("=== PRÉSTAMOS DEL SOCIO " + socioId + " ===");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Libro ISBN: " + rs.getInt("libro_isbn"));
                System.out.println("Fecha préstamo: " + rs.getString("fecha_prestamo"));
                System.out.println("Fecha devolución prevista: " + rs.getString("fecha_devolucion_prevista"));
                System.out.println("Fecha devolución real: " + rs.getString("fecha_devolucion_real"));
                System.out.println("Estado: " + rs.getString("estado"));
                System.out.println("-----------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Estado

    public static void listarPrestamosActivos() {

        String sql = "SELECT * FROM prestamos WHERE estado = 'PRESTADO'";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet rs = preparedStatement.executeQuery();

            System.out.println("PRESTADO");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Libro ISBN: " + rs.getInt("libro_isbn"));
                System.out.println("Socio ID: " + rs.getInt("socio_id"));
                System.out.println("Fecha préstamo: " + rs.getString("fecha_prestamo"));
                System.out.println("Fecha devolución prevista: " + rs.getString("fecha_devolucion_prevista"));
                System.out.println("Estado: " + rs.getString("estado"));
                System.out.println("-----------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Devolver libro

    public static void devolverLibro(int prestamoId, String fechaDevolucionReal) {

        String sql = "UPDATE prestamos SET fecha_devolucion_real = ?, estado = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, fechaDevolucionReal);
            ps.setString(2, "devuelto");
            ps.setInt(3, prestamoId);

            int filas = ps.executeUpdate();

            if (filas > 0) {
                System.out.println("Libro devuelto correctamente.");
            } else {
                System.out.println("No se encontró el préstamo.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
