package adapters.courses.interfaces;

import domain.entities.users.Usuario;

import java.util.ArrayList;
import java.util.Optional;

public interface RepositorioUsuarioInt {
    boolean addUser(Usuario user);
    boolean removeUser(int id);
    Optional<Usuario> buscarPorId(int id);
    ArrayList<Usuario> findAllUsers();
    ArrayList<Usuario> findByType(Class<? extends Usuario> userType);
}
