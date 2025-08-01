package adapters.courses.users;

import domain.entities.users.Usuario;
import adapters.courses.interfaces.RepositorioUsuarioInt;

import java.util.ArrayList;
import java.util.Optional;

public class RepositorioUsuario implements RepositorioUsuarioInt {
    private final ArrayList<Usuario> users;
    private int nextId = 1;

    public RepositorioUsuario() {
        this.users = new ArrayList<>();
    }

    @Override
    public boolean addUser(Usuario user) {
        if (user.obtenerId() == 0) {
            user.establecerId(nextId++);
        }
        users.add(user);
        return true;
    }

    @Override
    public boolean removeUser(int id) {
        int initialSize = users.size();
        users.removeIf(user -> user.obtenerId() == id);
        return users.size() < initialSize;
    }

    @Override
    public Optional<Usuario> buscarPorId(int id) {
        return users.stream()
                .filter(user -> user.obtenerId() == id)
                .findFirst();
    }

    @Override
    public ArrayList<Usuario> findAllUsers() {
        return new ArrayList<>(users);
    }

    @Override
    public ArrayList<Usuario> findByType(Class<? extends Usuario> userType) {
        ArrayList<Usuario> filteredUsers = new ArrayList<>();
        for (Usuario user : users) {
            if (userType.isInstance(user)) {
                filteredUsers.add(user);
            }
        }
        return filteredUsers;
    }
}
