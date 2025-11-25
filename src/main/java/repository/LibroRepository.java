package repository;

import java.sql.Statement;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;

import model.Libros;

public class LibroRepository {

    public void insertarLibro(Libros libros, int autor_id) {

        String sql = "INSERT INTO libros(titulo, autor_id, año_publicacion, cantidad_total, cantidad_disponible) VALUES(?,?,?,?,?)";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, libros.getTitulo());
            preparedStatement.setInt(2, libros.getAutor_id());
            preparedStatement.setInt(3, libros.getAño_publicacion());
            preparedStatement.setInt(4, libros.getCantidad_total());
            preparedStatement.setInt(5, libros.getCantidad_disponible());
            preparedStatement.executeUpdate();
            System.out.print("libro registrado correctamente");

        } catch (Exception e) {

            e.printStackTrace();
        }

    }

    public static List<Libros> listarLibros() {

        String sql = "SELECT * FROM LIBROS";

        List<Libros> libros = new ArrayList<>();

        try (Connection connection = Conexion.getConnection()) {

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                libros.add(new Libros(
                        resultSet.getInt("ISBN"),
                        resultSet.getString("TITULO"),
                        resultSet.getInt("AUTOR_ID"),
                        resultSet.getInt("AÑO_PUBLICACION"),
                        resultSet.getInt("CANTIDAD_TOTAL"),
                        resultSet.getInt("CANTIDAD_DISPONIBLE")

                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return libros;
    };

    // BUSCAR 

    public Libros buscarPorISBN(int isbn) {

        String sql = "SELECT * FROM libros WHERE isbn = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, isbn);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Libros libro = new Libros(isbn, sql, isbn, isbn, isbn, isbn);
                libro.setIsbn(rs.getInt("isbn"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor_id(rs.getInt("autor_id"));
                libro.setAño_publicacion(rs.getInt("año_publicacion"));
                libro.setCantidad_total(rs.getInt("cantidad_total"));
                libro.setCantidad_disponible(rs.getInt("cantidad_disponible"));

                return libro;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; // si no existe
    }

    // BUSCAR POR TÍTULO
  
    public List<Libros> buscarPorTitulo(String titulo) {

        String sql = "SELECT * FROM libros WHERE titulo LIKE ?";

        List<Libros> lista = new ArrayList<>();

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, "%" + titulo + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Libros libro = new Libros(0, sql, 0, 0, 0, 0);
                libro.setIsbn(rs.getInt("isbn"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor_id(rs.getInt("autor_id"));
                libro.setAño_publicacion(rs.getInt("año_publicacion"));
                libro.setCantidad_total(rs.getInt("cantidad_total"));
                libro.setCantidad_disponible(rs.getInt("cantidad_disponible"));

                lista.add(libro);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }


    // Actualizar



      public boolean actualizarLibros(Libros libros) {
        String sql = "UPDATE libros SET titulo = ?, año_publicacion = ?, cantidad_total= ? , cantidad_disponible= ? WHERE isbn = ?";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

                   
                    preparedStatement.setString(1, libros.getTitulo());
                    preparedStatement.setInt(2, libros.getAño_publicacion());
                    preparedStatement.setInt(3, libros.getCantidad_total());
                    preparedStatement.setInt(4, libros.getCantidad_disponible());
                     preparedStatement.setInt(5, libros.getIsbn());


            int filasActualizadas = preparedStatement.executeUpdate();
            return filasActualizadas > 0;

        } catch (SQLException e) {
            System.out.println("Error al actualizar Biblioteca: " + e.getMessage());
            return false;
        }
    }
    // Eliminar

    
 public Libros EliminarLibro(int isbn) {

        String sql = "DELETE  FROM Libros WHERE isbn = ?";
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setLong(1, isbn);
            preparedStatement.executeUpdate();

            System.out.println("Usuario Eliminado");

        } catch (Exception e) {
            e.printStackTrace();

        }
        return null;

    }


    

}
