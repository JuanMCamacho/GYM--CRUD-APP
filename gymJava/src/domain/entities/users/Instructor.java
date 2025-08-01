package domain.entities.users;

public class Instructor extends Usuario {
    private final int instructorId;

    public Instructor(String nombre, String apellidos, int id, String contacto, int instructorID) {
            super(nombre, apellidos, id, contacto);
            this.instructorId = instructorID;
    }

    public int getInstructorId() {
        return instructorId;
    }

    public void setInstructorId(int instructorId) {}

    @Override
    public String toString() {
        return "ID: " + obtenerId() + " - " + getNombre() + " " + getApellidos() + " (" + getContacto() + ")";
    }
}