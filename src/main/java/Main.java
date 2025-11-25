
import java.util.List;
import java.util.Scanner;

import model.Autores;
import model.Libros;
import model.Prestamos;
import model.Socios;
import repository.AutoresRepository;
import repository.LibroRepository;

import repository.PrestamoRepository;
import repository.SociosRepository;
import repository.PrestamoRepository;
import repository.PrestamoRepository;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AutoresRepository autoresRepository = new AutoresRepository();
        LibroRepository libroRepository = new LibroRepository();
        LibroRepository repo = new LibroRepository();
        PrestamoRepository repoprestamo = new PrestamoRepository();

        int opcionM;

        do {
            System.out.println("\n---SISTEMA DE BIBLIOTECA --");
            System.out.println("1. Gestión de Libros");
            System.out.println("2. Gestion de Socios");
            System.out.println("3. Prestamos y Devoluciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            opcionM = scanner.nextInt();
            scanner.nextLine();

            switch (opcionM) {
                case 1:
                    int opcionLibro;
                    do {

                        System.out.println("\n--- GESTIÓN DE LIBROS ---");
                        System.out.println("1. Añadir libro");
                        System.out.println("2. Buscar por ISBN");
                        System.out.println("3. Buscar por título");
                        System.out.println("4. Listar libros");
                        System.out.println("5. Actualizar libro");
                        System.out.println("6. Eliminar libro");
                        System.out.println("0. Volver");
                        System.out.print("Seleccione la opcion que quieres: ");
                        opcionLibro = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionLibro) {

                            case 1:

                                scanner.nextLine();
                                System.out.println("¿Autor ya existe? 1.SI 2.NO");
                                int opcionAutor = scanner.nextInt();

                                if (opcionAutor == 1) {

                                    scanner.nextLine();
                                    System.out.println("Autores");

                                    for (Autores autor : AutoresRepository.listarAutores()) {

                                        System.out.println("id " + autor.getId());
                                        System.out.println("Nombre " + autor.getNombre());

                                    }

                                    scanner.nextLine();

                                    System.out.println("REGISTRO DE LIBRO");

                                    System.out.print("Título del libro: ");
                                    String titulo = scanner.nextLine();

                                    System.out.print("ID del autor: ");
                                    int autor_id = scanner.nextInt();

                                    System.out.print("Año de publicación: ");
                                    int año_publicacion = scanner.nextInt();

                                    System.out.print("Cantidad total: ");
                                    int cantidad_total = scanner.nextInt();

                                    System.out.print("Cantidad disponible: ");
                                    int cantidad_disponible = scanner.nextInt();

                                    Libros libros = new Libros(titulo, autor_id, año_publicacion, cantidad_total,
                                            cantidad_disponible);

                                    libroRepository.insertarLibro(libros, autor_id);

                                } else if (opcionAutor == 2) {

                                    scanner.nextLine();
                                    System.out.println("Ingrese el nombre del autor: ");
                                    String nombre1 = scanner.nextLine();
                                    System.out.println("Ingrese la nacionalidad: ");
                                    String nacionalidad1 = scanner.nextLine();

                                    Autores autores1 = new Autores(nombre1, nacionalidad1);

                                    autoresRepository.insertarAutor(autores1);

                                    // mostrar

                                    scanner.nextLine();
                                    System.out.println("Autores");

                                    for (Autores autor : AutoresRepository.listarAutores()) {

                                        System.out.println("id " + autor.getId());
                                        System.out.println("Nombre " + autor.getNombre());

                                    }

                                    scanner.nextLine();

                                    System.out.println("REGISTRO DE LIBRO");

                                    System.out.print("Título del libro: ");
                                    String titulo = scanner.nextLine();

                                    System.out.print("ID del autor: ");
                                    int autor_id = scanner.nextInt();

                                    System.out.print("Año de publicación: ");
                                    int año_publicacion = scanner.nextInt();

                                    System.out.print("Cantidad total: ");
                                    int cantidad_total = scanner.nextInt();

                                    System.out.print("Cantidad disponible: ");
                                    int cantidad_disponible = scanner.nextInt();

                                    Libros libros = new Libros(titulo, autor_id, año_publicacion, cantidad_total,
                                            cantidad_disponible);

                                    libroRepository.insertarLibro(libros, autor_id);

                                } else {
                                    System.out.println("No es una de las opciones");
                                }

                                break;

                            case 2:

                                System.out.print("Ingrese el ISBN del libro: ");
                                int isbn = scanner.nextInt();

                                Libros libro = repo.buscarPorISBN(isbn);

                                if (libro != null) {
                                    System.out.println("\nLIBRO ENCONTRADO");
                                    System.out.println("ISBN: " + libro.getIsbn());
                                    System.out.println("Título: " + libro.getTitulo());
                                    System.out.println("Autor ID: " + libro.getAutor_id());
                                    System.out.println("Año publicación: " + libro.getAño_publicacion());
                                    System.out.println("Cantidad total: " + libro.getCantidad_total());
                                    System.out.println("Cantidad disponible: " + libro.getCantidad_disponible());
                                } else {
                                    System.out.println("No existe un libro con ese ISBN.");
                                }

                                break;
                            case 3:

                                System.out.print("Ingres título del libro: ");
                                String titulo = scanner.nextLine();

                                List<Libros> lista = repo.buscarPorTitulo(titulo);

                                if (lista.isEmpty()) {
                                    System.out.println("No se encontraron libros con ese título.");
                                } else {
                                    System.out.println("\nRESULTADOS");
                                    for (Libros l : lista) {
                                        System.out.println("ISBN: " + l.getIsbn() +
                                                " | Título: " + l.getTitulo() +
                                                " | Año: " + l.getAño_publicacion() +
                                                " | Disponible: " + l.getCantidad_disponible());
                                    }
                                }

                                break;
                            case 4:

                                scanner.nextLine();
                                System.out.println("Libros");

                                for (Libros libro1 : LibroRepository.listarLibros()) {

                                    System.out.println("id " + libro1.getIsbn());
                                    System.out.println("titulo " + libro1.getTitulo());
                                    System.out.println("Autor id " + libro1.getAutor_id());
                                    System.out.println("Disponibles " + libro1.getCantidad_disponible());

                                }
                                break;
                            case 5:

                                scanner.nextLine();

                                System.out.println("\nIngrese el ISBN del libro que desea actualizar: ");
                                int isbnActualizar = scanner.nextInt();

                                scanner.nextLine();

                                Libros libroActualizar = libroRepository.buscarPorISBN(isbnActualizar);

                                if (libroActualizar != null) {

                                    System.out.print("Ingrese el nuevo título: ");
                                    String nuevoTitulo = scanner.nextLine();

                                    System.out.print("Ingrese el nuevo año de publicación: ");
                                    int nuevoAnio = scanner.nextInt();

                                    System.out.print("Ingrese la nueva cantidad total: ");
                                    int nuevaCantidadTotal = scanner.nextInt();

                                    System.out.print("Ingrese la nueva cantidad disponible: ");
                                    int nuevaCantidadDisponible = scanner.nextInt();

                                    libroActualizar.setTitulo(nuevoTitulo);
                                    libroActualizar.setAño_publicacion(nuevoAnio);
                                    libroActualizar.setCantidad_total(nuevaCantidadTotal);
                                    libroActualizar.setCantidad_disponible(nuevaCantidadDisponible);

                                    boolean actualizado = libroRepository.actualizarLibros(libroActualizar);

                                    if (actualizado) {
                                        System.out.println("\nLibro actualizado correctamente:");
                                        System.out.println("ISBN: " + libroActualizar.getIsbn());
                                        System.out.println("Título: " + libroActualizar.getTitulo());
                                        System.out.println("Año: " + libroActualizar.getAño_publicacion());
                                        System.out.println("Cant. total: " + libroActualizar.getCantidad_total());
                                        System.out.println(
                                                "Cant. disponible: " + libroActualizar.getCantidad_disponible());
                                    } else {
                                        System.out.println("Error al actualizar el libro.");
                                    }

                                } else {
                                    System.out.println("\nNo se encontró ningún libro con ISBN: " + isbnActualizar);
                                }

                                break;
                            case 6:

                                scanner.nextLine();
                                System.out.println("Ingrese el isbn del libro que deseas eliminar ");
                                int isbn1 = scanner.nextInt();

                                Libros EliminarLibro = libroRepository.EliminarLibro(isbn1);

                                break;
                            case 0:
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }

                    } while (opcionLibro != 0);

                    break;

                case 2:
                    int opcionSocio;
                    do {
                        System.out.println("\n--- GESTIÓN DE SOCIOS ---");
                        System.out.println("1. Registrar socio");
                        System.out.println("2. Buscar por DNI");
                        System.out.println("3. Listar socios");
                        System.out.println("4. Modificar socio");
                        System.out.println("5. Eliminar socio");
                        System.out.println("0. Volver");
                        System.out.print("Seleccione: ");
                        opcionSocio = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionSocio) {
                            case 1:
                                scanner.nextLine();

                                System.out.println("REGISTRO SOCIOS");

                                System.out.print("Nombre: ");
                                String nombreSocio = scanner.nextLine();

                                System.out.print("Apellido: ");
                                String apellidoSocio = scanner.nextLine();

                                System.out.print("Identificacion: ");
                                int dniSocio = scanner.nextInt();

                                System.out.print("Telefono: ");
                                int telefonoSocio = scanner.nextInt();

                                Socios socios = new Socios(nombreSocio, apellidoSocio, dniSocio, telefonoSocio);

                                SociosRepository.InsertarSocios(socios);
                                break;
                                case 2:
                                System.out.print("DNI: ");
                                dni = scanner.nextLine();
                                Socio socio = reposocio.buscarPorDni(dni);
                                switch (socio != null ? 1 : 0) {
                                    case 1:
                                        System.out.println(socio);
                                        break;
                                    case 0:
                                        System.out.println("No encontrado.");
                                        break;
                                }
                                break;

                            case 3:
                                List<Socio> lista = reposocio.listarSocios();
                                for (Socio list : lista)
                                    System.out.println(list);
                                break;

                            case 4:
                                System.out.print("ID del socio: ");
                                int id = scanner.nextInt();
                                scanner.nextLine();
                                Socio modificado = null;
                                for (Socio socio2 : reposocio.listarSocios())
                                    if (socio2.getId() == id)
                                        modificado = socio2;
                                switch (modificado != null ? 1 : 0) {
                                    case 1:
                                        System.out.print("Nuevo nombre: ");
                                        modificado.setNombre(scanner.nextLine());
                                        System.out.print("Nuevo apellido: ");
                                        modificado.setApellido(scanner.nextLine());
                                        System.out.print("Nuevo DNI: ");
                                        modificado.setDni(scanner.nextLine());
                                        System.out.print("Nuevo teléfono: ");
                                        modificado.setTelefono(scanner.nextLine());
                                        switch (reposocio.actualizarSocio(modificado) ? 1 : 0) {
                                            case 1:
                                                System.out.println("Socio actualizado.");
                                                break;
                                            case 0:
                                                System.out.println("Error al actualizar.");
                                                break;
                                        }
                                        break;
                                    case 0:
                                        System.out.println("No encontrado.");
                                        break;
                                }
                                break;

                            case 5:
                                System.out.print("ID a eliminar: ");
                                int eid = scanner.nextInt();
                                scanner.nextLine();
                                reposocio.eliminarSocio(eid);

                                System.out.println("Socio eliminado.");

                                break;

                            case 0:
                                break;
                            default:
                                System.out.println("Opcion inválida.");
                        }

                    } while (opcionSocio != 0);
                    break;

                case 3:
                    int opcionPrestamo;
                    do {
                        System.out.println("\n--- PRSTAMOS Y DEVOLUCIONES ---");
                        System.out.println("1. Registrar préstamo");
                        System.out.println("2. Devolver libro");
                        System.out.println("3. Listar prestamos activos");
                        System.out.println("4. Listar prestamos por socio");
                        System.out.println("5. Ver libros prestados actualmente");
                        System.out.println("0. Volver");
                        System.out.print("Seleccione la opcion: ");
                        opcionPrestamo = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionPrestamo) {

                            case 1:
                                System.out.print("ISBN: ");
                                String isbn = scanner.nextLine();
                                System.out.print("ID socio: ");
                                int id = scanner.nextInt();
                                scanner.nextLine();
                                System.out.print("Fech prestamo (Año-Mes-Dia): ");
                                Date fecha1 = Date.valueOf(scanner.nextLine());
                                System.out.print("Fecha devolución (Año-Mes-Dia): ");
                                Date fecha2 = Date.valueOf(scanner.nextLine());
                                Prestamo prestamo = new prestamo(0, isbn, id, fecha1, fecha2, null, "prestado");

                                boolean registrado = repoprestamo.registrarPrestamo(prestamo);

                                if (registrado) {
                                    System.out.println("Préstamo registrado correctamente.");
                                } else {
                                    System.out.println("No se pudo registrar el préstamo.");
                                }

                                break;

                            case 2:
                                System.out.print("id prestamo ");
                                id = scanner.nextInt();
                                scanner.nextLine();
                                repoprestamo.devolverPrestamo(id);

                                System.out.println("Libro devuelto.");

                                break;

                            case 3:
                                List<prestamo> actuales = repoprestamo.librosPrestadosActuales();

                                for (prestamo act : actuales)
                                    System.out.println(act);

                                break;

                            case 4:
                                System.out.print("idd socio: ");
                                int prestamoP = scanner.nextInt();
                                scanner.nextLine();
                                List<prestamo> listapPrestamos = repoprestamo.listarPrestamos();

                                for (prestamo prestado : listapPrestamos) {
                                    if (prestado.getSocio() == prestamoP)
                                        System.out.println(prestado);
                                }

                                break;

                            case 5:
                                List<prestamo> listaPrestamos2 = repoprestamo.librosPrestadosActuales();

                                for (prestamo s2 : listaPrestamos2)
                                    System.out.println(s2);

                                break;

                            case 0:
                                break;
                            default:
                                System.out.println("Opción inválida.");
                        }

                    } while (opcionPrestamo != 0);
                    break;

                case 0:
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcionM != 0);

        scanner.close();
    }
}
