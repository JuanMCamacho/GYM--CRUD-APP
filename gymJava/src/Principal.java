import adapters.courses.cuourse.RepositorioCurso;
import adapters.courses.cuourse.ServicioCurso;
import adapters.courses.users.RepositorioUsuario;
import adapters.courses.users.ServicioUsuario;
import adapters.courses.users.RepositorioDBSuscriptor;
import adapters.courses.users.ServicioDBSuscriptor;
import adapters.courses.controller.Menu;

public class Principal {

    public static void main(String[] args) {

        RepositorioUsuario userRepository = new RepositorioUsuario();
        RepositorioCurso courseRepository = new RepositorioCurso();
        ServicioUsuario userService = new ServicioUsuario(userRepository);
        ServicioCurso courseService = new ServicioCurso(courseRepository, userRepository);

        RepositorioDBSuscriptor subscriberDBRepository = new RepositorioDBSuscriptor();
        ServicioDBSuscriptor subscriberDBService = new ServicioDBSuscriptor(subscriberDBRepository);

        Menu menu = new Menu(userService, courseService, subscriberDBService);
        menu.startMenu();
    }
}