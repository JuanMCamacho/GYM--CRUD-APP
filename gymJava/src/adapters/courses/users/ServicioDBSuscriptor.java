package adapters.courses.users;

import domain.entities.users.Suscriptor;

import java.util.List;
import java.util.Optional;

public class ServicioDBSuscriptor {
    private final RepositorioDBSuscriptor subscriberRepository;

    public ServicioDBSuscriptor(RepositorioDBSuscriptor subscriberRepository) {
        this.subscriberRepository = subscriberRepository;
    }

    public boolean addSubscriber(Suscriptor subscriber) {
        if (subscriber.obtenerId() == 0) {
            int nextId = subscriberRepository.getNextId();
            subscriber.establecerId(nextId);
        }
        return subscriberRepository.addSubscriber(subscriber);
    }

    public boolean removeSubscriber(int id) {
        return subscriberRepository.removeSubscriber(id);
    }

    public Optional<Suscriptor> findSubscriberById(int id) {
        return subscriberRepository.buscarPorId(id);
    }

    public void listAllSubscribers() {
        List<Suscriptor> subscribers = subscriberRepository.findAllSubscribers();
        if (subscribers.isEmpty()) {
            System.out.println("No hay suscriptores registrados en la base de datos.");
        } else {
            System.out.println("=== SUSCRIPTORES REGISTRADOS (BASE DE DATOS) ===");
            for (Suscriptor subscriber : subscribers) {
                System.out.println(subscriber);
            }
        }
    }

    public void listActiveSubscribers() {
        List<Suscriptor> activeSubscribers = subscriberRepository.findActiveSubscribers();
        if (activeSubscribers.isEmpty()) {
            System.out.println("No hay suscriptores activos en la base de datos.");
        } else {
            System.out.println("=== SUSCRIPTORES ACTIVOS (BASE DE DATOS) ===");
            for (Suscriptor subscriber : activeSubscribers) {
                System.out.println(subscriber);
            }
        }
    }

    public boolean updateSubscriber(Suscriptor subscriber) {
        return subscriberRepository.updateSubscriber(subscriber);
    }

    public boolean deactivateSubscriber(int id) {
        Optional<Suscriptor> subscriberOpt = findSubscriberById(id);
        if (subscriberOpt.isPresent()) {
            System.out.println("Desactivando suscriptor: " + subscriberOpt.get().getNombre() + " " + subscriberOpt.get().getApellidos());
            return subscriberRepository.deactivateSubscriber(id);
        } else {
            System.out.println("Suscriptor con ID " + id + " no encontrado.");
            return false;
        }
    }

    public boolean upgradeSubscriberMembership(int id, int newLevel) {
        Optional<Suscriptor> subscriberOpt = findSubscriberById(id);
        if (subscriberOpt.isPresent()) {
            Suscriptor subscriber = subscriberOpt.get();
            int oldLevel = subscriber.getMembershipLvl();
            subscriber.setMembershipLvl(newLevel);
            boolean updated = updateSubscriber(subscriber);
            if (updated) {
                System.out.println("Membresía actualizada de nivel " + oldLevel + " a nivel " + newLevel + " para " + subscriber.getNombre());
            }
            return updated;
        } else {
            System.out.println("Suscriptor con ID " + id + " no encontrado.");
            return false;
        }
    }

    public List<Suscriptor> getAllSubscribers() {
        return subscriberRepository.findAllSubscribers();
    }

    public List<Suscriptor> getActiveSubscribers() {
        return subscriberRepository.findActiveSubscribers();
    }
}
