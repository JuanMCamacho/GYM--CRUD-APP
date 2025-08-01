package adapters.courses.users;

import domain.entities.users.Instructor;
import domain.entities.users.Suscriptor;
import domain.entities.users.Usuario;
import adapters.courses.interfaces.RepositorioUsuarioInt;

import java.util.ArrayList;

public class ServicioUsuario {
    private final RepositorioUsuarioInt userRepository;

    public ServicioUsuario(RepositorioUsuarioInt userRepository) {
        this.userRepository = userRepository;
    }

    public boolean addUser(Usuario user) {
        return userRepository.addUser(user);
    }

    public boolean removeUser(int id) {
        return userRepository.removeUser(id);
    }

    public void listSubscribers() {
        ArrayList<Usuario> subscribers = userRepository.findByType(Suscriptor.class);
        if (subscribers.isEmpty()) {
            System.out.println("No hay suscriptores registrados.");
        } else {
            for (Usuario user : subscribers) {
                System.out.println(user);
            }
        }
    }

    public void listInstructors() {
        ArrayList<Usuario> instructors = userRepository.findByType(Instructor.class);
        if (instructors.isEmpty()) {
            System.out.println("No hay instructores registrados.");
        } else {
            for (Usuario user : instructors) {
                System.out.println(user);
            }
        }
    }

    public Usuario findUserById(int id) {
        return userRepository.buscarPorId(id).orElse(null);
    }
}