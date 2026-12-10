package bibliotecavideojuegos;

import bibliotecavideojuegos.dao.VideojuegoDAO;
import bibliotecavideojuegos.dao.PlataformaDAO;
import bibliotecavideojuegos.dao.DesarrolladoraDAO;
import java.util.Scanner;


public class BibliotecaVideojuegos {

    public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);

    VideojuegoDAO dao = new VideojuegoDAO();
    PlataformaDAO plataformaDAO = new PlataformaDAO();
    DesarrolladoraDAO desarrolladoraDAO = new DesarrolladoraDAO();
    
    int opcion;
    
    do {


    System.out.println("===== BIBLIOTECA DE VIDEOJUEGOS =====");
    System.out.println("1. Insertar videojuego");
    System.out.println("2. Mostrar videojuegos");
    System.out.println("3. Actualizar videojuego");
    System.out.println("4. Eliminar videojuego");
    System.out.println("5. Buscar videojuego");
    System.out.println("6. Insertar plataforma");
    System.out.println("7. Mostrar plataformas");
    System.out.println("8. Insertar desarrolladora");
    System.out.println("9. Mostrar desarrolladoras");
    System.out.println("10. Salir");

    System.out.print("Seleccione una opcion: ");

                
    opcion = teclado.nextInt();
    switch (opcion) {

case 1:

    teclado.nextLine();

    System.out.print("Titulo: ");
    String titulo = teclado.nextLine();

    if (dao.existeVideojuego(titulo)) {
    System.out.println("Error: ya existe un videojuego con ese titulo");
    break;
}
    if (titulo.isBlank()) {
        System.out.println("Error: el titulo no puede estar vacío");
        break;
    }

    System.out.print("Genero: ");
    String genero = teclado.nextLine();

    if (genero.isBlank()) {
        System.out.println("Error: el genero no puede estar vacío");
        break;
    }

    System.out.print("Estado: ");
    String estado = teclado.nextLine();

    if (estado.isBlank()) {
        System.out.println("Error: el estado no puede estar vacío");
        break;
    }

    System.out.print("ID de la plataforma: ");
    int plataformaId = teclado.nextInt();

    System.out.print("ID de la desarrolladora: ");
    int desarrolladoraId = teclado.nextInt();

    dao.insertarVideojuego(
            titulo,
            genero,
            estado,
            plataformaId,
            desarrolladoraId
    );

    break;

    case 2:

        dao.listarVideojuegos();

        break;
        
    case 3:

    System.out.print("ID del videojuego: ");
    int id = teclado.nextInt();

    if (!dao.existeVideojuegoPorId(id)) {
        System.out.println("No existe ningun videojuego con ese ID");
        break;
    }

    teclado.nextLine();

    System.out.print("Nuevo estado: ");
    String nuevoEstado = teclado.nextLine();

    if (nuevoEstado.isBlank()) {
        System.out.println("Error: el estado no puede estar vacío");
        break;
    }

    dao.actualizarEstadoVideojuego(id, nuevoEstado);

    break;    
         
    case 4:

            System.out.print("ID del videojuego a eliminar: ");
            int idEliminar = teclado.nextInt();

             dao.eliminarVideojuego(idEliminar);

        break;
        
    case 5:

            teclado.nextLine();

            System.out.print("Titulo a buscar: ");
            String tituloBuscar = teclado.nextLine();

            dao.buscarVideojuegoPorTitulo(tituloBuscar);

        break;
        
    case 6:

            teclado.nextLine();

            System.out.print("Nombre de la plataforma: ");
            String nombrePlataforma = teclado.nextLine();

            plataformaDAO.insertarPlataforma(nombrePlataforma);

        break;
        
    case 7:

            plataformaDAO.listarPlataformas();

        break;
        
    case 8:

           teclado.nextLine();

           System.out.print("Nombre de la desarrolladora: ");
           String nombreDesarrolladora = teclado.nextLine();

            desarrolladoraDAO.insertarDesarrolladora(nombreDesarrolladora);

        break;
         
    case 9:

            desarrolladoraDAO.listarDesarrolladoras();

        break;
        
    case 10:

            System.out.println("Saliendo de la aplicación...");

        break;
    
         default:

        System.out.println("Opción no disponible todavía");

}


    } while (opcion != 10);

}
}
