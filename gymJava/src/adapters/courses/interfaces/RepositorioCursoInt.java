package adapters.courses.interfaces;

import domain.entities.courses.Curso;

import java.util.ArrayList;
import java.util.Optional;

public interface RepositorioCursoInt {
    boolean addCourse(Curso course);
    boolean removeCourse(int courseNo);
    Optional<Curso> buscarPorId(int courseNo);
    ArrayList<Curso> findAllCourses();
}
