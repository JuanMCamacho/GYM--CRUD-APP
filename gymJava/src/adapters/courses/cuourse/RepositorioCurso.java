package adapters.courses.cuourse;

import domain.entities.courses.Curso;
import adapters.courses.interfaces.RepositorioCursoInt;

import java.util.ArrayList;
import java.util.Optional;

public class RepositorioCurso implements RepositorioCursoInt {
    private final ArrayList<Curso> courses;
    private int nextId = 1;

    public RepositorioCurso() {
        this.courses = new ArrayList<>();
    }

    @Override
    public boolean addCourse(Curso course) {
        if (course.getCourseNo() == 0) {
            course.setCourseNo(getNextId());
        }
        courses.add(course);
        return true;
    }

    @Override
    public boolean removeCourse(int courseNo) {
        int initialSize = courses.size();
        courses.removeIf(course -> course.getCourseNo() == courseNo);
        return courses.size() < initialSize;
    }

    @Override
    public Optional<Curso> buscarPorId(int courseNo) {
        return courses.stream()
                .filter(course -> course.getCourseNo() == courseNo)
                .findFirst();
    }

    @Override
    public ArrayList<Curso> findAllCourses() {
        return new ArrayList<>(courses);
    }

    public int getNextId() {
        return nextId++;
    }
}
