package adapters.courses.cuourse;

import domain.entities.courses.Curso;
import domain.entities.users.Instructor;
import domain.entities.users.Suscriptor;
import domain.entities.users.Usuario;
import adapters.courses.interfaces.RepositorioCursoInt;
import adapters.courses.interfaces.RepositorioUsuarioInt;

public class ServicioCurso {
    private final RepositorioCursoInt courseRepository;
    private final RepositorioUsuarioInt userRepository;

    public ServicioCurso(RepositorioCursoInt courseRepository, RepositorioUsuarioInt userRepository) {
        this.courseRepository = courseRepository;
        this.userRepository = userRepository;
    }

    public boolean addCourse(String name, String period, String description, int instructorId) {
        Usuario user = userRepository.buscarPorId(instructorId).orElse(null);
        if (!(user instanceof Instructor instructor)) {
            return false;
        }

        int courseId = ((RepositorioCurso) courseRepository).getNextId();
        Curso course = new Curso(courseId, period, name, description, instructor);
        return courseRepository.addCourse(course);
    }

    public boolean removeCourse(int courseNo) {
        return courseRepository.removeCourse(courseNo);
    }

    public boolean addSubscriber(int courseNo, int subscriberId) {
        Curso course = findCourseById(courseNo);
        if (course == null) {
            return false;
        }

        Usuario user = userRepository.buscarPorId(subscriberId).orElse(null);
        if (!(user instanceof Suscriptor subscriber)) {
            return false;
        }

        return course.addSubscriber(subscriber);
    }

    public boolean removeSubscriber(int courseNo, int subscriberId) {
        Curso course = findCourseById(courseNo);
        if (course == null) {
            return false;
        }

        Usuario user = userRepository.buscarPorId(subscriberId).orElse(null);
        if (!(user instanceof Suscriptor subscriber)) {
            return false;
        }

        return course.removeSubscriber(subscriber);
    }

    public Curso findCourseById(int courseNo) {
        return courseRepository.buscarPorId(courseNo).orElse(null);
    }

    public void listAllCourses() {
        var courses = courseRepository.findAllCourses();
        if (courses.isEmpty()) {
            System.out.println("No hay cursos registrados.");
            return;
        }

        for (Curso course : courses) {
            System.out.println(course);
        }
    }
}